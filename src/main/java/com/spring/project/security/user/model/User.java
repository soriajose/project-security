package com.spring.project.security.user.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @Column(name = "password", unique = true, nullable = false)
    private String password;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Enumerated(EnumType.STRING)
    private Role role;

    // --- IMPLEMENTACIÓN DE USERDETAILS (La interfaz que conecta con Spring Security) ---

    /*
     * Devuelve una lista de los permisos o roles que tiene este usuario.
     * Spring Security usa esto para saber a qué endpoints puede entrar (Autorización).
     * Ejemplo: Si tienes rol ADMIN, te deja entrar a /admin/**.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }


    /*
     * Indica si la cuenta ha expirado (ej: era una suscripción temporal).
     * return true = La cuenta es válida y NO ha expirado.
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /*
     * Indica si la cuenta está bloqueada (ej: por muchos intentos fallidos de login).
     * return true = La cuenta NO está bloqueada (el usuario puede entrar).
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }


    /*
     * Indica si la contraseña ha expirado (ej: políticas de seguridad corporativas de cambio cada 90 días).
     * return true = La credencial es válida y NO ha expirado.
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /*
     * Indica si el usuario está habilitado (ej: si confirmó su email o si fue baneado suavemente).
     * return true = El usuario está habilitado y puede loguearse.
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}
