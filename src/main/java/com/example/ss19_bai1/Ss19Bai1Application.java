package com.example.ss19_bai1;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class Ss19Bai1Application {


    public static void main(String[] args) {
        // SpringApplication.run(JavaWebServiceSession19Bai1Application.class, args);

        TokenService tokenService = new TokenService();

        String token = tokenService.generateAccessToken("admin");

        Claims claims = Jwts.parser()
                .setSigningKey("superSecretKey")
                .parseClaimsJws(token)
                .getBody();

        Date issuedAt = claims.getIssuedAt();
        Date expiration = claims.getExpiration();

        long difference = expiration.getTime() - issuedAt.getTime();

        System.out.println("Issued At : " + issuedAt);
        System.out.println("Expires At: " + expiration);

        System.out.println("Thời gian sống (ms): " + difference);

        System.out.println("Thời gian sống (phút): " + TimeUnit.MILLISECONDS.toMinutes(difference));
    }

}
