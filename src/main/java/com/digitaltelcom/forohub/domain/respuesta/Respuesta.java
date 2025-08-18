package com.digitaltelcom.forohub.domain.respuesta;

import com.digitaltelcom.forohub.domain.topico.Topico;
import com.digitaltelcom.forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "respuestas")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensaje;
    private LocalDateTime fechaCreacion;
    private Boolean solucion;

    @ManyToOne
    @JoinColumn(name = "topico_id")
    private Topico topico;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    public Respuesta(RespuestaCreateDTO datos, Topico topico, Usuario autor) {
        this.id = null;
        this.mensaje = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.solucion = true;
        this.topico = topico;
        this.autor = autor;
    }
}
