package com.digitaltelcom.forohub.controller;

import com.digitaltelcom.forohub.domain.perfil.Perfil;
import com.digitaltelcom.forohub.domain.perfil.PerfilCreateDTO;
import com.digitaltelcom.forohub.domain.perfil.PerfilRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfiles")
@SecurityRequirement(name = "bearer-key")
public class PerfilController {

    @Autowired
    private PerfilRepository perfilRepository;

    @Transactional
    @PostMapping
    public ResponseEntity<Perfil> crearPerfil(@RequestBody PerfilCreateDTO datos) {
        Perfil perfil = new Perfil(datos);
        return ResponseEntity.ok(perfilRepository.save(perfil));
    }

    @GetMapping
    public ResponseEntity<List<Perfil>> listarPerfiles() {
        return ResponseEntity.ok(perfilRepository.findAll());
    }
}
