package com.jwtstudy.jwt_oauth.jwt;

import com.jwtstudy.jwt_oauth.domain.Role;
import com.jwtstudy.jwt_oauth.exception.CustomException;
import com.jwtstudy.jwt_oauth.exception.ErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

//1.토큰생성(at,rt)
//2.토큰검증
//3.토큰에서 유저정보 꺼내기

@Component
@RequiredArgsConstructor
public class JwtProvider {
    //application.yaml의 jwt.secret 주입
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-expiration}")
    private Long accessExpiration;

    @Value("${jwt.refresh-expiration}")
    private Long refreshExpiration;
    //secret 문자열 > jwt 서명용 키 객체로 변환
    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    };

    //at 생성
    //subject : userId (토큰의 주인이 누군지)
    //claim : role (권한정보)
    //만료시간 : 현재시간 + accessExpiration
    public String generateAccessToken(Long userId, Role role) {
        return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("role",role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+accessExpiration))
                .signWith(getSigningKey())  //서명-위조 방지
                .compact();                 //최종 토큰 문자열 반환
    }
    //rt 생성
    //at 재발급용 → role 정보 불필요
    public String generateRefreshToken(Long userId) {
        return Jwts.builder()
                .subject(String.valueOf(userId))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+refreshExpiration))
                .signWith(getSigningKey())
                .compact();
    }

    //AT 토큰 문자열 파싱
    private Claims parseClaims(String token){
        try{
            return Jwts.parser()
                    .verifyWith(getSigningKey()) //서명검증
                    .build()
                    .parseSignedClaims(token)  //토큰파싱
                    .getPayload();              //데이터 반환
        }catch (ExpiredJwtException e){
            throw new CustomException(ErrorCode.EXPIRED_ACCESS_TOKEN);
        }catch (JwtException e){
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }
    }

    //RT 토큰 문자열 파싱
    private Claims parseRefreshClaims(String token){
        try{
            return Jwts.parser()
                    .verifyWith(getSigningKey()) //서명검증
                    .build()
                    .parseSignedClaims(token)  //토큰파싱
                    .getPayload();              //데이터 반환
        }catch (ExpiredJwtException e){
            throw new CustomException(ErrorCode.EXPIRED_REFRESH_TOKEN);
        }catch (JwtException e){
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }
    }

    //토큰 유효성 검증
    //1. null체크
    //2. 서명 위변조 여부 확인
    //3. 만료 여부 확인

    //AT 유효성검사
    public void validateToken(String token) {
        if (token == null) throw new CustomException(ErrorCode.INVALID_TOKEN);
        parseClaims(token);
    }

    //RT 유효성검사
    public void validateRefreshToken(String token) {
        if(token == null) throw new CustomException(ErrorCode.INVALID_TOKEN);
        parseRefreshClaims(token);
    }


    //토큰 커스텀 클레임에서 Id 추출
    public Long getUserIdFromToken(String token) {
        return Long.valueOf(parseClaims(token).getSubject());
    }
    //토큰 커스텀 클레임에서 role 추출
    public String getRoleFromToken(String token) {
        return parseClaims(token).get("role", String.class);
    }

    //refreshtoken builder용 만료시간 반환
    public LocalDateTime getRefreshTokenExpiry(){
        return LocalDateTime.now().plusSeconds(refreshExpiration/1000);
    }
}
