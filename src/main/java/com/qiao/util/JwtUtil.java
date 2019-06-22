package com.qiao.util;

import com.qiao.dto.ResultMsg;
import com.qiao.exception.BizException;
import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.security.Key;
import java.util.Date;

/**
 * @Description: jwt操作类
 */
@Component
public class JwtUtil {

    @Value("${jwt.SecretKey}")
    private String secretKey;

    /**
     * @param id
     * @param subject
     * @param ttlMillis
     * @return
     * @Description: 生成token
     */
    public String createToken(String id, String subject, long ttlMillis) {
        // 定义签名算法
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);
        // 定义签名密钥
        byte[] apiKeySecretBytes = DatatypeConverter.parseBase64Binary(secretKey);
        Key signingKey = new SecretKeySpec(apiKeySecretBytes, signatureAlgorithm.getJcaName());
        // 定义body
        JwtBuilder builder =
                Jwts.builder().setId(id).setIssuedAt(now).setSubject(subject).signWith(signatureAlgorithm, signingKey);
        // 定义过期时间
        if (ttlMillis >= 0) {
            long expMillis = nowMillis + ttlMillis;
            Date exp = new Date(expMillis);
            builder.setExpiration(exp);
        }
        // 编码
        return builder.compact();
    }

    /**
     * @param token
     * @return
     * @Description: 解析token
     */
    public Claims parseToken(String token) {
        Claims claims = null;
        try {
            claims = Jwts.parser().setSigningKey(DatatypeConverter.parseBase64Binary(secretKey))
                    .parseClaimsJws(token).getBody();
        } catch (ExpiredJwtException | SignatureException e) {
            throw new BizException(ResultMsg.ERROR_Login);
        }
        if(claims == null){
            throw new BizException(ResultMsg.ERROR_USER_EXIST);
        }
        return claims;
    }


}
