package com.forohub.Foro_Hub.controller;

import com.forohub.Foro_Hub.domain.respuesta.DatosActualizarRespuesta;
import com.forohub.Foro_Hub.domain.respuesta.DatosListadoRespuesta;
import com.forohub.Foro_Hub.domain.respuesta.DatosRegistroRespuesta;
import com.forohub.Foro_Hub.domain.respuesta.DatosRespuestaRespuesta;
import com.forohub.Foro_Hub.domain.respuesta.Respuesta;
import com.forohub.Foro_Hub.domain.respuesta.RespuestaRepository;
import com.forohub.Foro_Hub.domain.topico.Topico;
import com.forohub.Foro_Hub.domain.topico.TopicoRepository;
import com.forohub.Foro_Hub.domain.usuario.Usuario;
import com.forohub.Foro_Hub.domain.usuario.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/respuestas")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Respuestas", description = "CRUD de respuestas a tópicos del foro")
public class RespuestaController {

    private final RespuestaRepository respuestaRepository;
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public RespuestaController(RespuestaRepository respuestaRepository,
                               TopicoRepository topicoRepository,
                               UsuarioRepository usuarioRepository) {
        this.respuestaRepository = respuestaRepository;
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    @Operation(summary = "Registrar respuesta", description = "Crea una respuesta para un tópico existente")
    @ApiResponse(responseCode = "201", description = "Respuesta creada")
    @ApiResponse(responseCode = "400", description = "Tópico o autor no encontrado")
    public ResponseEntity<DatosRespuestaRespuesta> registrar(
            @RequestBody @Valid DatosRegistroRespuesta datos,
            UriComponentsBuilder uriBuilder) {

        Topico topico = topicoRepository.getReferenceById(datos.topicoId());
        Usuario autor = (Usuario) usuarioRepository.findById(datos.autorId()).orElse(null);
        if (autor == null) {
            return ResponseEntity.badRequest().build();
        }

        Respuesta respuesta = new Respuesta(datos, topico, autor);
        respuestaRepository.save(respuesta);

        URI uri = uriBuilder.path("/respuestas/{id}").buildAndExpand(respuesta.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosRespuestaRespuesta(respuesta));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar respuesta", description = "Modifica el mensaje y/o marca como solución")
    @ApiResponse(responseCode = "200", description = "Respuesta actualizada")
    @ApiResponse(responseCode = "404", description = "Respuesta no encontrada")
    public ResponseEntity<DatosRespuestaRespuesta> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarRespuesta datos) {

        var optional = respuestaRepository.findById(id);
        if (!optional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Respuesta respuesta = optional.get();
        respuesta.actualizar(datos);

        return ResponseEntity.ok(new DatosRespuestaRespuesta(respuesta));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar respuesta")
    @ApiResponse(responseCode = "204", description = "Respuesta eliminada")
    @ApiResponse(responseCode = "404", description = "Respuesta no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!respuestaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        respuestaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalle de respuesta")
    @ApiResponse(responseCode = "200", description = "Respuesta encontrada")
    @ApiResponse(responseCode = "404", description = "Respuesta no encontrada")
    public ResponseEntity<DatosRespuestaRespuesta> detalle(@PathVariable Long id) {
        return respuestaRepository.findById(id)
                .map(r -> ResponseEntity.ok(new DatosRespuestaRespuesta(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Listar respuestas", description = "Listado paginado. Filtra opcionalmente por ?topicoId=X")
    public ResponseEntity<Page<DatosListadoRespuesta>> listar(
            @RequestParam(required = false) Long topicoId,
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable pageable) {

        Page<DatosListadoRespuesta> page;
        if (topicoId != null) {
            page = respuestaRepository.findByTopicoId(topicoId, pageable)
                    .map(DatosListadoRespuesta::new);
        } else {
            page = respuestaRepository.findAll(pageable)
                    .map(DatosListadoRespuesta::new);
        }
        return ResponseEntity.ok(page);
    }
}
