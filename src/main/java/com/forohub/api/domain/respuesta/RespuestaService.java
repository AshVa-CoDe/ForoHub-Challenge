package com.forohub.api.domain.respuesta;

import com.forohub.api.domain.topico.Topico;
import com.forohub.api.domain.topico.TopicoService;
import com.forohub.api.domain.usuario.Usuario;
import com.forohub.api.domain.usuario.UsuarioService;
import com.forohub.api.infra.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RespuestaService {

    private final RespuestaRepository respuestaRepository;
    private final TopicoService topicoService;
    private final UsuarioService usuarioService;

    public RespuestaService(RespuestaRepository respuestaRepository, TopicoService topicoService, UsuarioService usuarioService) {
        this.respuestaRepository = respuestaRepository;
        this.topicoService = topicoService;
        this.usuarioService = usuarioService;
    }

    @Transactional
    public DatosDetalleRespuesta crear(DatosRegistroRespuesta datos) {
        Topico topico = topicoService.buscarPorId(datos.topicoId());
        Usuario autor = usuarioService.buscarPorId(datos.autorId());
        Respuesta respuesta = respuestaRepository.save(new Respuesta(datos.mensaje(), topico, autor));
        return new DatosDetalleRespuesta(respuesta);
    }

    public List<DatosDetalleRespuesta> listar() {
        return respuestaRepository.findAll().stream().map(DatosDetalleRespuesta::new).toList();
    }

    public DatosDetalleRespuesta detalle(Long id) {
        return new DatosDetalleRespuesta(buscarPorId(id));
    }

    @Transactional
    public DatosDetalleRespuesta actualizar(Long id, DatosActualizarRespuesta datos) {
        Respuesta respuesta = buscarPorId(id);
        respuesta.actualizar(datos.mensaje(), datos.solucion());
        return new DatosDetalleRespuesta(respuesta);
    }

    @Transactional
    public void eliminar(Long id) {
        Respuesta respuesta = buscarPorId(id);
        respuestaRepository.delete(respuesta);
    }

    private Respuesta buscarPorId(Long id) {
        return respuestaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Respuesta no encontrada."));
    }
}
