package com.spring.project.security.auth.service;

import com.spring.project.security.auth.dto.AuthLoginRequestDTO;
import com.spring.project.security.auth.dto.AuthRegisterRequestDTO;
import com.spring.project.security.auth.dto.AuthResponseDTO;
import com.spring.project.security.security.jwt.JwtService;
import com.spring.project.security.user.model.Role;
import com.spring.project.security.user.model.User;
import com.spring.project.security.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponseDTO login(AuthLoginRequestDTO loginRequest) {

        // 1. Autenticar usando el Manager de Spring (esto verifica usuario y password)
        // Si falla, lanza una excepción automáticamente.
        // Si las credenciales son incorrectas, lanza una excepción (BadCredentialsException)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // 2. Si llegamos acá, es que el usuario y password son correctos.
        // Buscamos al usuario en la DB para generar el token.
        UserDetails user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(); // Aquí podrías lanzar una excepción personalizada

        // 3. Generamos el token
        String jwtToken = jwtService.generateToken(user);

        // 4. Retornamos el token
        return AuthResponseDTO.builder()
                .token(jwtToken)
                .build();
    }

    public AuthResponseDTO register(AuthRegisterRequestDTO registerRequest) {

        // Verificar si el usuario ya existe
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }

        // Crear el usuario
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setRole(Role.USER); // rol por defecto

        // Guardar en DB
        userRepository.save(user);

        // Generar token (auto-login)
        String token = jwtService.generateToken(user);

        // Respuesta
        return AuthResponseDTO.builder()
                .token(token)
                .build();
    }

}
