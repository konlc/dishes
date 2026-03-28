package com.etoak.common.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;


public class JwtUtil {

    public static final String SECRET_STRING = "ZWFkZXIucGF5bG9hZC5zaW5nbmF0dXJl";

    //签名密钥
    public static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    // 过期时间 12 小时
    public static final long EXPIRE = 1000 * 60 * 60 * 12;

    /**
     * 创建 JWT
     */
    public static String create(Map<String, Object> payloadMap) {
        Date issueDate = new Date();
        Date expiryDate = new Date(issueDate.getTime()+ EXPIRE);
        return Jwts.builder()
                .signWith(SECRET_KEY)
                .setClaims(payloadMap)
                .setIssuedAt(issueDate)
                .setExpiration(expiryDate)
                .compact();
    }

    public static Map<String, Object> parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
