package com.itxinfei.groupbuy.common.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtHelper {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(JwtHelper.class);

    private static long tokenExpiration = 365L * 24 * 60 * 60 * 1000;
    // jjwt 0.12 起签名密钥必须是 SecretKey，HS512 要求密钥长度不少于 64 字节
    private static String tokenSignKey =
            "itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy-itxinfei-groupbuy";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(tokenSignKey.getBytes(StandardCharsets.UTF_8));

    //根据userId+userName生成token字符串
    public static String createToken(Long userId, String userName) {
        String token = Jwts.builder()
                .subject("itxinfei-groupbuy-USER")
                .expiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .claim("userId", userId)
                .claim("userName", userName)
                .signWith(KEY)
                .compact();
        return token;
    }

    public static Long getUserId(String token) {
        if (StringUtils.isEmpty(token)) return null;

        Jws<Claims> claimsJws = Jwts.parser().verifyWith(KEY).build().parseSignedClaims(token);
        Claims claims = claimsJws.getPayload();
        Object userId = claims.get("userId");
        return userId instanceof Number ? ((Number) userId).longValue() : null;
    }

    public static String getUserName(String token) {
        if (StringUtils.isEmpty(token)) return "";

        Jws<Claims> claimsJws = Jwts.parser().verifyWith(KEY).build().parseSignedClaims(token);
        Claims claims = claimsJws.getPayload();
        return claims.get("userName", String.class);
    }

    public static void removeToken(String token) {
        //jwttoken无需删除，客户端扔掉即可。
    }

    public static void main(String[] args) {
        String token = JwtHelper.createToken(1L, "admin");
        log.info(token);

        log.info("{}", JwtHelper.getUserId(token));
        log.info(JwtHelper.getUserName(token));
    }
}