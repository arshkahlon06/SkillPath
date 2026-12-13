
package ie.dbs.skillpath.config;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.repository.UserRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.http.HttpMethod;

// Marks this class as a source of Spring configuration.
@Configuration
public class SecurityConfig {

    // Creates a BCrypt password encoder bean.
    // Used to hash passwords and verify login passwords.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Loads the registered user from PostgreSQL during login.
    @Bean
    public UserDetailsService userDetailsService(
            UserRepository userRepository) {

        // Spring Security provides the submitted email here.
        return email -> {

            // Search for the user using their email.
            // If no user is found, throw an exception.
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found"));

            // Convert our application's User entity into
            // a Spring Security user object.
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPasswordHash())
                    .roles(user.getRole().name())
                    .build();
        };
    }

    // Defines the security rules for incoming HTTP requests.
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // Controls which users can access different URLs.
                .authorizeHttpRequests(auth -> auth

                        // Public pages and static resources.
                        .requestMatchers(
                                "/", "/login", "/register",
                                "/css/**", "/js/**", "/images/**"
                        ).permitAll()

                        // Allows everyone to access GET API requests.
                        .requestMatchers(HttpMethod.GET, "/api/**").permitAll()

                        // Only administrators can access admin pages.
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // Only students can access student pages.
                        .requestMatchers("/student/**").hasRole("STUDENT")

                        // All other requests require authentication.
                        .anyRequest().authenticated()
                )

                // Configures form-based login.
                .formLogin(form -> form

                        // Uses our custom Thymeleaf login page.
                        .loginPage("/login")

                        // URL where Spring Security processes login details.
                        .loginProcessingUrl("/login")

                        // Runs after successful authentication.
                        .successHandler((request, response, authentication) -> {

                            // Check whether the logged-in user is an admin.
                            boolean isAdmin = authentication.getAuthorities()
                                    .stream()
                                    .anyMatch(authority ->
                                            authority.getAuthority()
                                                    .equals("ROLE_ADMIN"));

                            // Redirect based on the user's role.
                            if (isAdmin) {
                                response.sendRedirect("/admin/dashboard");
                            } else {
                                response.sendRedirect("/student/dashboard");
                            }
                        })

                        // Redirects back to login if authentication fails.
                        .failureUrl("/login?error")

                        // Allows everyone to access the login process.
                        .permitAll()
                )

                // Configures logout functionality.
                .logout(logout -> logout

                        // Redirects the user to the homepage after logout.
                        .logoutSuccessUrl("/")

                        .permitAll()
                );

        // Builds and returns the configured security filter chain.
        return http.build();
    }
}
