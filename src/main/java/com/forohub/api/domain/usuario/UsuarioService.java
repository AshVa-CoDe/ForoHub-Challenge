package com.forohub.api.domain.usuario;

import com.forohub.api.infra.exception.ConflictException;
import com.forohub.api.infra.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public DatosRespuestaUsuario crear(DatosRegistroUsuario datos) {
        if (usuarioRepository.findByEmail(datos.email()).isPresent()) {
            throw new ConflictException("Ya existe un usuario registrado con ese email.");
        }

        Usuario usuario = new Usuario(
                datos.nombre(),
                datos.email(),
                passwordEncoder.encode(datos.password()),
                datos.perfil(),
                true
        );

        return new DatosRespuestaUsuario(usuarioRepository.save(usuario));
    }

    public List<DatosRespuestaUsuario> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(DatosRespuestaUsuario::new)
                .toList();
    }

    public DatosRespuestaUsuario detalle(Long id) {
        return new DatosRespuestaUsuario(buscarPorId(id));
    }

    @Transactional
    public DatosRespuestaUsuario actualizar(Long id, DatosActualizarUsuario datos) {
        Usuario usuario = buscarPorId(id);
        usuarioRepository.findByEmail(datos.email())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new ConflictException("Ya existe otro usuario registrado con ese email.");
                });

        usuario.actualizar(datos.nombre(), datos.email(), datos.perfil(), datos.activo());
        return new DatosRespuestaUsuario(usuario);
    }

    @Transactional
    public void eliminar(Long id) {
        Usuario usuario = buscarPorId(id);
        usuarioRepository.delete(usuario);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado."));
    }
}
