package com.digitaltelcom.forohub.domain.respuesta;

import java.time.LocalDateTime;

public record RespuestaResponseDTO(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        Boolean solucion,
        String autorNombre
) {}
