package com.digitaltelcom.forohub.controller;

import com.digitaltelcom.forohub.domain.curso.Curso;
import com.digitaltelcom.forohub.domain.curso.CursoRepository;
import com.digitaltelcom.forohub.domain.topico.*;
import com.digitaltelcom.forohub.domain.usuario.Usuario;
import com.digitaltelcom.forohub.domain.usuario.UsuarioRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity crearTopico(@RequestBody @Valid  TopicoCreateDTO datosTopico, UriComponentsBuilder uriComponentsBuilder) {
        Usuario autor = usuarioRepository.findById(datosTopico.autorId()).orElseThrow();
        Curso curso = cursoRepository.findById(datosTopico.cursoId()).orElseThrow();

        Topico topico = new Topico(datosTopico, autor, curso);
        topicoRepository.save(topico);

        var uri = uriComponentsBuilder.path("topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DetallesTopicoDTO(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListaTopico>> listarTopicos(@PageableDefault(size=10, sort={"cursoNombre"}) Pageable paginacion) {
        var page = topicoRepository.findAllByStatusTrue(paginacion).map(DatosListaTopico::new);

        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallarTopico (@PathVariable Long id) {
        var topico = topicoRepository.getReferenceById(id);

        if (!topico.getStatus()) {
                return ResponseEntity.notFound().build();
            }

        return ResponseEntity.ok(new DetallesTopicoDTO(topico));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody @Valid ActualizaTopicoDTO datosTopico) {

        Optional<Topico> topicoOptional = topicoRepository.findById(id);

        if (topicoOptional.isPresent()) {
            Topico topico = topicoOptional.get();

            Usuario autor = null;
            if (datosTopico.autorId() != null) {
                autor = usuarioRepository.findById(datosTopico.autorId()).orElseThrow();
            }

            Curso curso = null;
            if (datosTopico.cursoId() != null) {
                curso = cursoRepository.findById(datosTopico.cursoId()).orElseThrow();
            }

            if (!topico.getStatus()) {
                return ResponseEntity.notFound().build();
            }

            topico.ActualizarInformaciones(datosTopico, autor, curso);

            return ResponseEntity.ok(new DetallesTopicoDTO(topico));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        var topico = topicoRepository.getReferenceById(id);
        topico.eliminar();

        return ResponseEntity.noContent().build();
    }

}
