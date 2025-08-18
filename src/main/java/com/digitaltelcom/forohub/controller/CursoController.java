package com.digitaltelcom.forohub.controller;

import com.digitaltelcom.forohub.domain.curso.Curso;
import com.digitaltelcom.forohub.domain.curso.CursoCreateDTO;
import com.digitaltelcom.forohub.domain.curso.CursoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearer-key")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity<Curso> crearCurso(@RequestBody CursoCreateDTO datos) {
        Curso curso = new Curso(datos);
        return ResponseEntity.ok(cursoRepository.save(curso));
    }

    @GetMapping
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerCurso(@PathVariable Long id) {
        return cursoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
