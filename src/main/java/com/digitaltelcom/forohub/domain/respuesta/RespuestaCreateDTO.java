package com.digitaltelcom.forohub.domain.respuesta;

public record RespuestaCreateDTO(
        String mensaje,
        Long topicoId,
        Long autorId,
        Boolean solucion
) {}
