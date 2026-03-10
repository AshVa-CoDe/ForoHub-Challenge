package com.forohub.api.domain.topico;

import com.forohub.api.domain.curso.Curso;
import com.forohub.api.domain.curso.CursoRepository;
import com.forohub.api.domain.usuario.Usuario;
import com.forohub.api.domain.usuario.UsuarioRepository;
import com.forohub.api.infra.exception.ConflictException;
import com.forohub.api.infra.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @Transactional
    public DatosDetalleTopico crear(DatosRegistroTopico datos) {
        validarDuplicado(datos.titulo(), datos.mensaje(), null);
        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new ResourceNotFoundException("Autor no encontrado."));
        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado."));

        Topico topico = topicoRepository.save(new Topico(datos.titulo(), datos.mensaje(), autor, curso));
        return new DatosDetalleTopico(topico);
    }

    public Page<DatosListadoTopico> listar(String curso, Pageable pageable) {
        Page<Topico> pagina = (curso == null || curso.isBlank())
                ? topicoRepository.findAll(pageable)
                : topicoRepository.findAllByCursoNombreContainingIgnoreCase(curso, pageable);
        return pagina.map(DatosListadoTopico::new);
    }

    public DatosDetalleTopico detalle(Long id) {
        return new DatosDetalleTopico(buscarPorId(id));
    }

    @Transactional
    public DatosDetalleTopico actualizar(Long id, DatosActualizarTopico datos) {
        Topico topico = buscarPorId(id);
        validarDuplicado(datos.titulo(), datos.mensaje(), id);
        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado."));

        topico.actualizar(datos.titulo(), datos.mensaje(), curso, datos.status());
        return new DatosDetalleTopico(topico);
    }

    @Transactional
    public void eliminar(Long id) {
        Topico topico = buscarPorId(id);
        topicoRepository.delete(topico);
    }

    public Topico buscarPorId(Long id) {
        return topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado."));
    }

    private void validarDuplicado(String titulo, String mensaje, Long idActual) {
        boolean existe = idActual == null
                ? topicoRepository.existsByTituloIgnoreCaseAndMensajeIgnoreCase(titulo, mensaje)
                : topicoRepository.existsByTituloIgnoreCaseAndMensajeIgnoreCaseAndIdNot(titulo, mensaje, idActual);
        if (existe) {
            throw new ConflictException("Ya existe un tópico con el mismo título y mensaje.");
        }
    }
}
