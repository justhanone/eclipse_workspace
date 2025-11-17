package com.naver.example.naverlogin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
            		.requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**")
            		.permitAll().anyRequest().authenticated() // 나머지는 인증 필요
            )
            .formLogin(formLogin -> formLogin
                .loginPage("/login") // 커스텀 로그인 페이지 URL
                .permitAll()
            )
            .oauth2Login(oauth2 -> oauth2
                .loginPage("/login") // OAuth2 로그인도 이 페이지에서 시작
            );

        return http.build();
    }
}