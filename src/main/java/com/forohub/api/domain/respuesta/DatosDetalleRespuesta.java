package com.forohub.api.domain.respuesta;

import java.time.LocalDateTime;

public record DatosDetalleRespuesta(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        boolean solucion,
        Long topicoId,
        String autor
) {
    public DatosDetalleRespuesta(Respuesta respuesta) {
        this(
                respuesta.getId(),
                respuesta.getMensaje(),
                respuesta.getFechaCreacion(),
                respuesta.isSolucion(),
                respuesta.getTopico().getId(),
                respuesta.getAutor().getNombre()
        );
    }
}
