package com.digitaltelcom.forohub.domain.topico;

import com.digitaltelcom.forohub.domain.curso.Curso;
import com.digitaltelcom.forohub.domain.respuesta.Respuesta;
import com.digitaltelcom.forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "topicos", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"titulo"}), // Restricción para que 'titulo' sea único
        @UniqueConstraint(columnNames = {"mensaje"})  // Restricción para que 'mensaje' sea único
})
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    private Boolean status;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL)
    private List<Respuesta> respuestas;

    public Topico(TopicoCreateDTO datosTopico, Usuario autor, Curso curso) {
        this.id = null;
        this.titulo = datosTopico.titulo();
        this.mensaje = datosTopico.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.status = true;
        this.autor = autor;
        this.curso = curso;

    }

    public void ActualizarInformaciones(@Valid ActualizaTopicoDTO datosTopico, Usuario autor, Curso curso) {
        if (datosTopico.titulo() != null && !datosTopico.titulo().trim().isEmpty()) {
            this.titulo = datosTopico.titulo();
        }

        if (datosTopico.mensaje() != null && !datosTopico.mensaje().trim().isEmpty()) {
            this.mensaje = datosTopico.mensaje();
        }

        if (autor != null) {
            this.autor = autor;
        }

        if (curso != null) {
            this.curso = curso;
        }
    }

    public void eliminar() {
        this.status = false;
    }
}
