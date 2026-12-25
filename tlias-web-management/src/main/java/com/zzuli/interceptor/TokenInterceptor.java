package com.zzuli.interceptor;

import com.zzuli.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1，获取请求路径
        String requestURI = request.getRequestURI();

        //2，判断是否是登录接口，如果路径包含/login，直接放行
        if(requestURI.contains("/login")) {
            return true;
        }
        //3，获取请求头token，判断token是否为空，如果为空，返回401
        String token = request.getHeader("token");
        if(token == null || token.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //4，解析token，如果失败，返回401
        try {
            JwtUtils.parseJwt(token);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //5，如果解析成功，放行
        return true;
    }
}
