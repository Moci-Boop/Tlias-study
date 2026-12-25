package com.zzuli.filter;

import com.zzuli.utils.CurrentHolder;
import com.zzuli.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter("/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        //1，获取请求路径
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        String requestURI = httpServletRequest.getRequestURI();

        //2，判断是否是登录接口，如果路径包含/login，直接放行
        if(requestURI.contains("/login")) {
            chain.doFilter(request, response);
            return;
        }
        //3，获取请求头token，判断token是否为空，如果为空，返回401
        String token = httpServletRequest.getHeader("token");
        if(token == null || token.isEmpty()) {
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //4，解析token，如果失败，返回401
        try {
            Claims claims = JwtUtils.parseJwt(token);
            Integer userId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(userId);
        } catch (Exception e) {
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //5，如果解析成功，放行
        chain.doFilter(request, response);

        CurrentHolder.remove();
    }
}