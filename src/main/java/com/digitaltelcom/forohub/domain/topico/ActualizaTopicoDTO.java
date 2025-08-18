package com.digitaltelcom.forohub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record ActualizaTopicoDTO(
        Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        Long autorId,
        Long cursoId
) {
}
