package com.museo.louvre.config;

import com.museo.louvre.security.CuentaVigente;
import com.museo.louvre.security.Identidad;
import com.museo.louvre.entity.Usuario;
import com.museo.louvre.repository.Usuarios;
import com.museo.louvre.service.*;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

@Configuration
public class Seguridad {
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService identidad(Usuarios usuarios, Cuentas cuentas) {
        return correo -> {
            Usuario usuario = usuarios.findByCorreo(Cuentas.normalizar(correo))
                    .orElseThrow(() -> new UsernameNotFoundException("Credenciales incorrectas"));
            return new Identidad(usuario, cuentas.habilitado(usuario));
        };
    }

    @Bean
    SecurityFilterChain cadenaSeguridad(HttpSecurity http, Cuentas cuentas, Usuarios usuarios, Bitacora bitacora)
            throws Exception {
        return http.authorizeHttpRequests(rutas -> rutas
                    .requestMatchers("/", "/museo", "/exposiciones", "/exposiciones/*", "/login",
                            "/registro", "/css/**", "/js/**", "/images/**", "/vendor/**", "/error").permitAll()
                    .requestMatchers("/admin/**").hasRole("ADMINISTRADOR")
                    .requestMatchers("/empleado/**").hasRole("EMPLEADO")
                    .requestMatchers("/cliente/**").hasRole("CLIENTE")
                    .requestMatchers("/panel").authenticated()
                    .anyRequest().denyAll())
                .formLogin(login -> login.loginPage("/login").usernameParameter("correo")
                    .successHandler((req, res, sesion) -> {
                        Identidad identidad = (Identidad) sesion.getPrincipal();
                        bitacora.registrar(identidad.getUsername(), "LOGIN_EXITOSO", "usuarios", identidad.id(),
                                "Sesión iniciada");
                        res.sendRedirect(req.getContextPath() + "/panel");
                    })
                    .failureHandler((req, res, error) -> {
                        String correo = Cuentas.normalizar(java.util.Objects.toString(req.getParameter("correo"), ""));
                        var usuario = correo.length() <= 254 ? usuarios.findByCorreo(correo)
                                : java.util.Optional.<Usuario>empty();
                        bitacora.registrar(usuario.map(u -> u.correo).orElse("visitante"), "LOGIN_FALLIDO",
                                "usuarios", usuario.map(u -> u.id).orElse(null), "Credenciales o estado inválidos");
                        res.sendRedirect(req.getContextPath() + "/login?error");
                    }))
                .logout(logout -> logout.logoutSuccessHandler((req, res, sesion) -> {
                    if (sesion != null && sesion.getPrincipal() instanceof Identidad identidad) {
                        bitacora.registrar(identidad.getUsername(), "CIERRE_SESION", "usuarios",
                                identidad.id(), "Sesión cerrada por el usuario");
                    }
                    res.sendRedirect(req.getContextPath() + "/login?salida");
                }))
                .requestCache(cache -> cache.disable())
                .sessionManagement(sesion -> sesion.sessionFixation(fijacion -> fijacion.changeSessionId()))
                .addFilterBefore(new CuentaVigente(usuarios, cuentas), AuthorizationFilter.class)
                .build();
    }
}
