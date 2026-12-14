package com.belgrano.spartacusgym.mappers;

import com.belgrano.spartacusgym.dto.AuthResponseDTO;
import com.belgrano.spartacusgym.dto.RegisterRequestDTO;
import com.belgrano.spartacusgym.models.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(RegisterRequestDTO dto, String passwordEncriptada) {
        if (dto == null) {
            return null;
        }
        String rolAsignado = (dto.getRol() != null && !dto.getRol().isBlank())
                ? dto.getRol().toUpperCase()
                : "ADMIN";

        return new Usuario(dto.getUsername(), passwordEncriptada, rolAsignado);
    }

    public AuthResponseDTO toAuthResponseDTO(Usuario usuario, String token) {
        if (usuario == null) {
            return null;
        }
        return new AuthResponseDTO(token, usuario.getUsername(), usuario.getRol());
    }
}