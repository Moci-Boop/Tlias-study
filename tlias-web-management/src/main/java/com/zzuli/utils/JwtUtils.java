
package com.zzuli.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // JWT 签名密钥
    private static final String SIGN_KEY = "aXRoZWltYQ==";

    // 令牌过期时间：12小时
    private static final Long EXPIRE_TIME = 12 * 60 * 60 * 1000L;

    /**
     * 生成JWT令牌
     * @param claims 需要存储到令牌中的数据
     * @return JWT令牌字符串
     */
    public static String generateJwt(Map<String, Object> claims) {

        String jwt = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, SIGN_KEY)
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .compact();

        return jwt;
    }

    /**
     * 解析JWT令牌
     * @param token JWT令牌
     * @return 解析后的Claims对象
     */
    public static Claims parseJwt(String token) {

        Claims claims = Jwts.parser()
                .setSigningKey(SIGN_KEY)
                .parseClaimsJws(token)
                .getBody();

        return claims;
    }
}
