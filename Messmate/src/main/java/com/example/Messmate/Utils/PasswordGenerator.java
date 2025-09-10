package com.example.Messmate.Utils;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class PasswordGenerator {

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";
    private static final int PASSWORD_LENGTH = 6;


    public  static  String GeneratePassword(){
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH) ;
        for(int  i = 0 ; i<PASSWORD_LENGTH ; i++){

            sb.append( CHARACTERS.charAt(  random.nextInt(CHARACTERS.length()) ) ) ;

        }
        return  sb.toString() ;

    }




}
