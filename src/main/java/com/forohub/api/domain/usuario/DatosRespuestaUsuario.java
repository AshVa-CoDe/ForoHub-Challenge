package com.forohub.api.domain.usuario;

import com.forohub.api.domain.common.PerfilUsuario;

public record DatosRespuestaUsuario(
        Long id,
        String nombre,
        String email,
        PerfilUsuario perfil,
        boolean activo
) {
    public DatosRespuestaUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getPerfil(), usuario.isActivo());
    }
}
