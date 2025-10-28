package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        // 허용할 출처(Origin) - 모든 출처 허용
        config.addAllowedOriginPattern("*");
        
        // 허용할 HTTP 메서드
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("PATCH");
        config.addAllowedMethod("OPTIONS");
        
        // 허용할 헤더
        config.addAllowedHeader("*");
        
        // 인증 정보 허용 (쿠키, 인증 토큰 등)
        config.setAllowCredentials(true);
        
        // preflight 요청의 결과를 캐시할 시간 (초)
        config.setMaxAge(3600L);
        
        // 모든 경로에 CORS 설정 적용
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}
