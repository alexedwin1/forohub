package com.digitaltelcom.forohub.controller;

import com.digitaltelcom.forohub.domain.perfil.Perfil;
import com.digitaltelcom.forohub.domain.perfil.PerfilRepository;
import com.digitaltelcom.forohub.domain.usuario.Usuario;
import com.digitaltelcom.forohub.domain.usuario.UsuarioCreateDTO;
import com.digitaltelcom.forohub.domain.usuario.UsuarioRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearer-key")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<Usuario> crearUsuario(@RequestBody UsuarioCreateDTO dto) {

        Set<Perfil> perfiles = new HashSet<>(perfilRepository.findAllById(dto.perfilesIds()));

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre());
        usuario.setCorreoElectronico(dto.correoElectronico());
        usuario.setContrasena(dto.contrasena());
        usuario.setPerfiles(perfiles);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return ResponseEntity.created(URI.create("/usuarios/" + usuarioGuardado.getId()))
                .body(usuarioGuardado);
    }
}