package com.belgrano.spartacusgym.services;

import com.belgrano.spartacusgym.dto.AuthResponseDTO;
import com.belgrano.spartacusgym.dto.LoginRequestDTO;
import com.belgrano.spartacusgym.dto.RegisterRequestDTO;
import com.belgrano.spartacusgym.mappers.UsuarioMapper;
import com.belgrano.spartacusgym.models.Usuario;
import com.belgrano.spartacusgym.repositories.UsuarioRepository;
import com.belgrano.spartacusgym.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UsuarioMapper usuarioMapper;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       AuthenticationManager authenticationManager,
                       UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.usuarioMapper = usuarioMapper;
    }

    public AuthResponseDTO registrar(RegisterRequestDTO request) {
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("El nombre de usuario '" + request.getUsername() + "' ya está registrado");
        }

        String passwordEncriptada = passwordEncoder.encode(request.getPassword());
        Usuario nuevoUsuario = usuarioMapper.toEntity(request, passwordEncriptada);
        Usuario guardado = usuarioRepository.save(nuevoUsuario);

        String token = jwtService.generateToken(guardado);
        return usuarioMapper.toAuthResponseDTO(guardado, token);
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        String token = jwtService.generateToken(usuario);
        return usuarioMapper.toAuthResponseDTO(usuario, token);
    }
}