package com.jwtstudy.jwt_oauth.jwt;

import com.jwtstudy.jwt_oauth.exception.CustomException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    // OncePerRequestFilter → 요청당 딱 한 번만 실행되는 필터

    private final JwtProvider jwtProvider;

    public String resolveToken(HttpServletRequest request){
        String bearer = request.getHeader("Authorization");
        if(bearer != null && bearer.startsWith("Bearer ")){
            return bearer.substring(7);
        }
        return null;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

    //토큰꺼내기 + 유효한지 검증 > springsecurity에 저장
        String token = resolveToken(request);
        System.out.println("token:"+token);
        try {
            if(request.getRequestURI().equals("/auth/reissue")){
                filterChain.doFilter(request, response); //토큰검증없이 통과
                return;
            }
            if(token != null){
                jwtProvider.validateToken(token); //void, 실패시 예외
                //springsecurity 저장 : 유저정보추출>객체생성>저장
                Long userId = jwtProvider.getUserIdFromToken(token);
                String role = jwtProvider.getRoleFromToken(token);

                //인가를 위한 객체 : 인증정보관리객체
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userId,
                                null, //인증 확인 완료
                                List.of(new SimpleGrantedAuthority(role))
                                //한유저가 여러 권한을 가질 수 있음 > list
                        );

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }catch(CustomException e){
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().println(e.getErrorCode().getMessage());
            return;
        }
        //다음 필터 > 없으면 컨트롤러진입
        filterChain.doFilter(request, response);
    }
}