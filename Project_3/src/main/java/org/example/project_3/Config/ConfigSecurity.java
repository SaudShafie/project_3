package org.example.project_3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class ConfigSecurity {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/v1/customer/register").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/employee/register").permitAll()

                        .requestMatchers("/api/v1/user/**").hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/v1/customer/get-all").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/customer/get-by-id").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/customer/get-my-profile").hasAuthority("CUSTOMER")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/customer/update").hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/customer/delete").hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/v1/employee/get-all").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/employee/get-by-id").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/employee/get-my-profile").hasAuthority("EMPLOYEE")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/employee/update").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/employee/delete").hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/v1/account/create").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/account/activate").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/account/block").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/account/get-by-id").hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/account/get-my-accounts").hasAuthority("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/v1/account/get-by-customer").hasAnyAuthority("EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/account/deposit").hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/account/withdraw").hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/account/transfer").hasAnyAuthority("CUSTOMER", "EMPLOYEE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/account/delete").hasAuthority("ADMIN")

                        .anyRequest().authenticated()
                )
                .logout(logout -> logout
                        .logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )
                .httpBasic(httpBasic -> {});
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
