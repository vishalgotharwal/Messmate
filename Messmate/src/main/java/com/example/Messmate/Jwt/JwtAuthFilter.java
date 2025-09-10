package com.example.Messmate.Jwt;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

 @Autowired JwtVerifier jwtVerifier ;


    private static final List<String> EXCLUDED_PATHS = List.of(
            "/api/users/login",
            "/oauth2/",
            "/login",
            "/error" ,
            "/favicon.ico"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        System.out.println("🔥 JwtAuthFilter running for  : " + request.getRequestURI());

        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);


            try {

                DecodedJWT decodedJWT =    jwtVerifier.verifyToken(token) ;


                Long Userid  = decodedJWT.getClaim("Userid").asLong();
                String roleName = decodedJWT.getClaim("roleName").asString();

                request.setAttribute("Userid", Userid);
                request.setAttribute("roleName", roleName);


            }
            catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid or expired JWT token: " + e.getMessage());
                return;
            }
        }

        filterChain.doFilter(request, response);


        }
@Override
protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
    String path = request.getRequestURI();
    return EXCLUDED_PATHS.stream().anyMatch(path :: startsWith) ;
}
}
