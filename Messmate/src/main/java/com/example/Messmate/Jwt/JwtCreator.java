package com.example.Messmate.Jwt;

import com.auth0.jwt.JWT ;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtCreator {

    @Value("${jwt.secret}")
    private String jwtsecret;

    @Value("${jwt.issuer}")
    private String issuer;

    public String generateToken(String roleName , Long UserId) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(jwtsecret);
            return JWT.create()
                    .withIssuer(issuer)
                    .withClaim("roleName", roleName)
                    .withClaim("Userid" , UserId)
                    .sign(algorithm);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
