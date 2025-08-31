package com.example.Messmate.Jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtVerifier {

    @Value("${jwt.secret}")
    private  String jwtSecret ;

    @Value("${jwt.issuer}")
    private String issuer;

    public  DecodedJWT verifyToken(String Token){

        try{
            Algorithm algorithm = Algorithm.HMAC256(jwtSecret) ;
            return  JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build()
                    .verify(Token) ;
        }
        catch (JWTVerificationException e ){
            throw new RuntimeException("invalid or expired Jwt token :" + e.getMessage() ) ;
        }

    }
}