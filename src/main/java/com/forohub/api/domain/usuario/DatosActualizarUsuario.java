package com.forohub.api.domain.usuario;

import com.forohub.api.domain.common.PerfilUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DatosActualizarUsuario(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Email @Size(max = 120) String email,
        @NotNull PerfilUsuario perfil,
        @NotNull Boolean activo
) {
}
