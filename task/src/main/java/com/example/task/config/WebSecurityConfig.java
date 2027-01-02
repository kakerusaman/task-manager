package com.example.task.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.task.service.CustomUserDetailsService;

@Configuration // 設定クラスであることを伝える
@EnableWebSecurity // WebSecurity機能を有効にしている
public class WebSecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) throws Exception {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        // authorizeHttpRequests URLごとのアクセス権限を設定
        http
            .authenticationProvider(provider)
            .authorizeHttpRequests((requests) -> requests
            .requestMatchers("/login", "/register").permitAll() // ログインをしていなくてもアクセスできるパスを設定する
            .anyRequest().authenticated() // 上記のアクセス制限以外のものは全てログインをしていないとアクセスできないことを設定している
    )
    .formLogin((form) -> form
        .loginPage("/login")
        .loginProcessingUrl("/login/authenticate")    // POST をここで受け付ける
        .successHandler((request, response, authentication) ->
                response.setStatus(HttpStatus.OK.value()))            // 成功 → 200
        .failureHandler((request, response, exception) ->
                response.setStatus(HttpStatus.UNAUTHORIZED.value()))  // 失敗 → 401
        .permitAll()
    )   
    // ★追加：CSRF対策は一時的に無効にする（ステップ4で有効に戻す）
    .csrf((csrf) -> csrf.disable());

    //.logout(LogoutConfigurer::permitAll);

    return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
