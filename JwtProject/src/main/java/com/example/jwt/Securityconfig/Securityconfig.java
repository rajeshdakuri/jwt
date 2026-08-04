package com.example.jwt.Securityconfig;


import com.example.jwt.Filters.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class Securityconfig {

    @Autowired
    JwtFilter jwtFilter;

    /**
     * security filter chain bean configuration
     * mapping endpoints as per the authentication required
     * disabling csrf because jwt protects from csrf no need of csrf token.
     * if we don't disable we will get 403
     * making session stateless because jwt is stateless we don't want to create session
     * and validate that if we use that jwt won't make much sense
     * @param http
     * @return
     * @throws Exception
     */
    @Bean
    SecurityFilterChain defaultSecurityFilterchain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests((request)->request
                .requestMatchers("/user/save","/authtoken/Generation","/error","/h2-console/**").permitAll()
                        .anyRequest().authenticated())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
            return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * letting the spring boot know our own user details service
     * so that it knows from where it should fetch user details.
     * @return
     */
    //no need to register these beans manually in latest spring boot versions. 
    //daoauthentication provider automatically considers customuserdetailsservice if there is any similarly for password encoder as well
    // @Bean
    // public UserDetailsService userDetailsService()
    // {
    //     return new UserInfoDetailService();
    // }

    // @Bean
    // public AuthenticationProvider authenticationProvider()
    // {
    //     DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService());
    //     daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
    //     return daoAuthenticationProvider;
    // }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception
    {
        return configuration.getAuthenticationManager();
    }
}
