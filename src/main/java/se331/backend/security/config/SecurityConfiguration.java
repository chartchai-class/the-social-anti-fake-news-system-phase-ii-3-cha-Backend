package se331.backend.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler; // Import if needed for custom logout
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity // Enables method-level security (e.g., @PreAuthorize)
public class SecurityConfiguration {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    // private final LogoutHandler logoutHandler; // Uncomment for custom logout

    /**
     * Defines the main security filter chain for all HTTP requests.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Disable CSRF (Cross-Site Request Forgery)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Configure CORS (Cross-Origin Resource Sharing)
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // 3. Define authorization rules
                .authorizeHttpRequests(authorize -> authorize
                        // 3.1. Allow public access to auth endpoints
                        .requestMatchers("/api/v1/auth/**").permitAll()

                        // 3.2. Allow public read-only access (GET) to news
                        .requestMatchers(HttpMethod.GET, "/api/v1/news/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/news").permitAll() // Explicitly permit base endpoint

                        // 3.3. Allow any authenticated user (READER, MEMBER, ADMIN) to vote
                        .requestMatchers(HttpMethod.POST, "/api/v1/news/*/votes").authenticated() // Adjust path as needed

                        // 3.4. Only allow MEMBER or ADMIN to submit new news
                        .requestMatchers(HttpMethod.POST, "/api/v1/news").hasAnyRole("MEMBER", "ADMIN")

                        // 3.5. Only allow ADMIN to manage users and delete content
                        .requestMatchers("/api/v1/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/news/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/votes/**").hasRole("ADMIN")

                        // 3.6. All other requests must be authenticated
                        .anyRequest().authenticated()
                )

                // 4. Set session management to STATELESS (we don't store session info on the server)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 5. Set the custom authentication provider (from ApplicationConfig)
                .authenticationProvider(authenticationProvider)

                // 6. Add the custom JWT filter to run before the standard auth filter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        // 7. Optional: Configure logout
        // .logout(logout -> logout
        //         .logoutUrl("/api/v1/auth/logout")
        //         .addLogoutHandler(logoutHandler)
        //         .logoutSuccessHandler((request, response, authentication) -> SecurityContextHolder.clearContext())
        // );

        return http.build();
    }

    /**
     * Defines the CORS configuration bean.
     * This allows your frontend (e.g., http://localhost:5173) to make requests to this backend.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        // Allow your frontend origin
        config.setAllowedOriginPatterns(List.of("http://localhost:5173", "http://127.0.0.1:5173")); // Add any other origins as needed
        // Allow all standard methods
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        // Allow all headers
        config.setAllowedHeaders(List.of("*"));
        // Allow credentials (like cookies and auth headers)
        config.setAllowCredentials(true);
        // Expose headers needed by the frontend (e.g., for pagination)
        config.setExposedHeaders(List.of("x-total-count"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // Apply this config to all paths
        return source;
    }
}

