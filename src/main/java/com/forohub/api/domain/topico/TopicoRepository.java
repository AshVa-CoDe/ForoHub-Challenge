package com.forohub.api.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloIgnoreCaseAndMensajeIgnoreCase(String titulo, String mensaje);
    boolean existsByTituloIgnoreCaseAndMensajeIgnoreCaseAndIdNot(String titulo, String mensaje, Long id);
    Page<Topico> findAllByCursoNombreContainingIgnoreCase(String curso, Pageable pageable);
}
