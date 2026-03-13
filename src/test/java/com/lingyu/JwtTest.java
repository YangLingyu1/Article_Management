package com.lingyu;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void testGen(){
        //JWT令牌
        Map<String,Object> claims=new HashMap<>();
        claims.put("id",1);
        claims.put("username","ZhangSan");
        String token=JWT.create()
                .withClaim("user",claims)//添加载荷
                .withExpiresAt(new Date(System.currentTimeMillis()+1000*60*60*12))//过期时间
                .sign(Algorithm.HMAC256("itheima"));//指定算法,配置秘钥
        System.out.println(token);
    }
    @Test
    public void testParse(){
        //定义字符串，接收用户传递过来的字符串
        String token="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IlpoYW5nU2FuIn0sImV4cCI6MTc0NDgwODUzMH0.7PqdPvvXJWLY3c8GGknrjwZA_3Sanb_HreFkPCOpTpw";
        //require申请 build创造 JWTVerifier验证器
        JWTVerifier jwtVerifier=JWT.require(Algorithm.HMAC256("itheima")).build();
        DecodedJWT decodedJWT= jwtVerifier.verify(token);//验证token，生成一个解析后的JWT对象
        Map<String, Claim> claims = decodedJWT.getClaims();
        System.out.println(claims.get("user"));

    }
}
