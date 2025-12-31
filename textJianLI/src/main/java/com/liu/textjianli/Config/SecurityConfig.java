package com.liu.textjianli.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    /**
     * 密码加密器
     * 使用 BCrypt 算法对密码进行加密存储
     * BCrypt 特点：自带加盐、不可逆、安全性高
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public UserDetailsService userDetailsService() {
        // 使用密码加密器对明文密码 123456 进行加密
        String encryptPwd = passwordEncoder().encode("123456");

        // 创建用户详情对象
        UserDetails testUser = User.withUsername("test")  // 用户名
                .password(encryptPwd)                       // 加密后的密码
                .roles("USER")                              // 赋予的角色
                .build();

        // 使用内存用户管理器存储用户信息
        return new InMemoryUserDetailsManager(testUser);
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 关闭 CSRF 防护
                .csrf(csrf -> csrf.disable())

                // 2. 配置请求授权规则
                .authorizeHttpRequests(auth -> auth
                        // /HelloWorld 接口需要认证后才能访问
                        .requestMatchers("/HelloWorld").authenticated()
                        // 其他所有接口允许匿名访问
                        .anyRequest().permitAll()
                )

                // 3. 开启表单登录
                // 自动提供 POST /login 登录接口，接收 username 和 password 参数
                // 登录接口本身允许匿名访问（permitAll）
                .formLogin(form -> form.permitAll());

        // 构建并返回 SecurityFilterChain
        return http.build();
    }
}