package com.example.task.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // 設定クラスであることを伝える
@EnableWebSecurity // WebSecurity機能を有効にしている
public class WebSecurityConfig {
    @Bean 
    SecurityFilterChain securityFilterChain(HttpSecurity http) {
        // authorizeHttpRequests URLごとのアクセス権限を設定
        http .authorizeHttpRequests((requests) -> requests
            .requestMatchers("/login", "/register").permitAll() // ログインをしていなくてもアクセスできるパスを設定する
            .anyRequest().authenticated() // 上記のアクセス制限以外のものは全てログインをしていないとアクセスできないことを設定している
    )
    .formLogin((form) -> form
        .loginPage("/login")
        .permitAll()
    )   
    .logout(LogoutConfigurer::permitAll);

    return http.build();
    }
}
