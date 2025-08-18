package com.digitaltelcom.forohub.domain.usuario;

import java.util.List;

public record UsuarioCreateDTO(
        String nombre,
        String correoElectronico,
        String contrasena,
        List<Long> perfilesIds
) {}