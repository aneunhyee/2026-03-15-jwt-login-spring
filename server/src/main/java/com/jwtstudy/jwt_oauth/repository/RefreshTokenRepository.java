package com.jwtstudy.jwt_oauth.repository;

import com.jwtstudy.jwt_oauth.domain.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    //userId로 토큰찾기
    Optional<RefreshToken> findByToken(String token);

    //토큰 삭제
    void deleteByToken(String token);

    //토큰 유효한지 확인
    boolean existsByToken(String token);

    //기존의 토큰이 있는지 확인
}
