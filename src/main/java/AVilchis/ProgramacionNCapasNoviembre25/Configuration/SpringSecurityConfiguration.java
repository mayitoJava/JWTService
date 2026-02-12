package AVilchis.ProgramacionNCapasNoviembre25.Configuration;

import AVilchis.ProgramacionNCapasNoviembre25.Components.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfiguration {

    private JwtFilter jwtFilter;

    public SpringSecurityConfiguration(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors().disable()
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(config -> config
                .requestMatchers("/login").permitAll()
                .requestMatchers("/api/usuarios/Usuario/*")
                .hasAnyAuthority("ROLE_Usuario")
                .requestMatchers("/api/usuarios/**", "/api/rol/**")
                .hasAnyAuthority("ROLE_Administrador", "ROLE_Usuario")
                .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
