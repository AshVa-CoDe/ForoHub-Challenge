package com.forohub.api.controller;

import com.forohub.api.domain.respuesta.DatosActualizarRespuesta;
import com.forohub.api.domain.respuesta.DatosDetalleRespuesta;
import com.forohub.api.domain.respuesta.DatosRegistroRespuesta;
import com.forohub.api.domain.respuesta.RespuestaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    private final RespuestaService respuestaService;

    public RespuestaController(RespuestaService respuestaService) {
        this.respuestaService = respuestaService;
    }

    @PostMapping
    public ResponseEntity<DatosDetalleRespuesta> registrar(@RequestBody @Valid DatosRegistroRespuesta datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(respuestaService.crear(datos));
    }

    @GetMapping
    public ResponseEntity<List<DatosDetalleRespuesta>> listar() {
        return ResponseEntity.ok(respuestaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleRespuesta> detalle(@PathVariable Long id) {
        return ResponseEntity.ok(respuestaService.detalle(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DatosDetalleRespuesta> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarRespuesta datos) {
        return ResponseEntity.ok(respuestaService.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        respuestaService.eliminar(id);
    }
}
