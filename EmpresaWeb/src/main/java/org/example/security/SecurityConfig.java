package org.example.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

/**
 * Usamos esta clase para configurar la seguridad de la aplicación con Spring Security.
 * Hay dos cadenas de filtros: una que usaremos para la API REST
 * y la otra para las páginas web basicamente para el formulario de login.
 * Los usuarios y sus roles están en la base de datos y las contraseñas van cifradas con BCrypt basicamente en hash.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Cadena de filtros para la API REST. Se aplica solo a las URL que empiezan por /api.
     * Cualquier usuario autenticado puede consultar (GET), pero solo el ADMIN puede
     * crear, modificar o borrar. No usa sesión: las credenciales viajan en cada petición.
     *
     * @param http objeto con el que Spring nos deja construir la configuración
     * @return devuelve la cadena de filtros ya construida
     * @throws Exception nos saldrá si la configuración no es válida
     */
    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**")
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/api/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().hasRole("ADMIN"))
                .httpBasic(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sesion -> sesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }

    /**
     * Cadena de filtros para las páginas web. El CSS y el login son públicos,
     * editar y guardar empleados es solo para el ADMIN y todo lo demás
     * necesita haber iniciado sesión. Aquí el CSRF sigue activo.
     *
     * @param http objeto con el que Spring nos deja construir la configuración
     * @return devuelve la cadena de filtros ya construida
     * @throws Exception nos saldrá si la configuración no es válida
     */
    @Bean
    @Order(2)
    public SecurityFilterChain webFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/login").permitAll()
                        .requestMatchers("/empleados/editar", "/empleados/guardar").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll())
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll());
        return http.build();
    }

    /**
     * Con esto Spring lee los usuarios y sus roles de las tablas users y authorities
     *
     * @param dataSource conexión a la base de datos que ya crea Spring Boot
     * @return devuelve el servicio que busca a los usuarios
     */
    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    /**
     * Con esto se cifran y se comparan las contraseñas (BCrypt). Nunca se guardan en claro
     *
     * @return devuelve el codificador de contraseñas
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}