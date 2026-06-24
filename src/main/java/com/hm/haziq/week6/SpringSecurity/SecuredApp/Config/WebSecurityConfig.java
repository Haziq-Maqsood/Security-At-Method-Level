package com.hm.haziq.week6.SpringSecurity.SecuredApp.Config;


import com.hm.haziq.week6.SpringSecurity.SecuredApp.Filters.JWTAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Permissions.POST_VIEW;
import static com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Role.ADMIN;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class WebSecurityConfig {
    private final JWTAuthFilter  jwtAuthFilter;

    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/error","/auth/**").permitAll()
//                        .requestMatchers(HttpMethod.GET,"/Posts").hasAuthority(POST_VIEW.name())
                        .requestMatchers("/Posts/**").hasRole(ADMIN.name())
                        .anyRequest().authenticated())
                .csrf(csrfconfig -> csrfconfig.disable())
                .sessionManagement(sessionManagement ->
                        sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
//                .formLogin(Customizer.withDefaults());
        return http.build();

    }



    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }


//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//        UserDetails normalUser = User
//                .withUsername("zeqi")
//                .password(passwordEncoder.encode("zeqi"))
//                .roles("USER")
//                .build();
//        UserDetails testUser = User
//                .withUsername("zeqi1")
//                .password(passwordEncoder.encode("zeqi2"))
//                .roles("TEST")
//                .build();
//        UserDetails AdminUser = User
//                .withUsername("user")
//                .password(passwordEncoder.encode("haziq"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(normalUser, testUser, AdminUser);
//    }


}
