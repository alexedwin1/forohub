package com.digitaltelcom.forohub.controller;

import com.digitaltelcom.forohub.domain.respuesta.Respuesta;
import com.digitaltelcom.forohub.domain.respuesta.RespuestaCreateDTO;
import com.digitaltelcom.forohub.domain.respuesta.RespuestaRepository;
import com.digitaltelcom.forohub.domain.topico.Topico;
import com.digitaltelcom.forohub.domain.topico.TopicoRepository;
import com.digitaltelcom.forohub.domain.usuario.Usuario;
import com.digitaltelcom.forohub.domain.usuario.UsuarioRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/respuestas")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearer-key")
public class RespuestaController {

    @Autowired
    private final RespuestaRepository respuestaRepository;

    @Autowired
    private final TopicoRepository topicoRepository;

    @Autowired
    private final UsuarioRepository usuarioRepository;

    @Transactional
    @PostMapping
    public ResponseEntity<Respuesta> crearRespuesta(@RequestBody RespuestaCreateDTO datos) {
        Topico topico = topicoRepository.findById(datos.topicoId())
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Respuesta respuesta = new Respuesta(datos, topico, autor);
        return ResponseEntity.ok(respuestaRepository.save(respuesta));
    }

    @GetMapping
    public List<Respuesta> listarRespuestas() {
        return respuestaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Respuesta> obtenerRespuesta(@PathVariable Long id) {
        return respuestaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}