package com.digitaltelcom.forohub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Page<Topico> findAllByStatusTrue(Pageable paginacion);

    boolean existsByTituloAndIdNot(String titulo, Long id);
    boolean existsByMensajeAndIdNot(String mensaje, Long id);
}
