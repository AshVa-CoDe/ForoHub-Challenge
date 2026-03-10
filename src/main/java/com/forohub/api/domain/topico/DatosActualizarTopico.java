package com.forohub.api.domain.topico;

import com.forohub.api.domain.common.EstadoTopico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DatosActualizarTopico(
        @NotBlank @Size(max = 150) String titulo,
        @NotBlank String mensaje,
        @NotNull Long cursoId,
        @NotNull EstadoTopico status
) {
}
