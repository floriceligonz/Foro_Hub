package com.forohub.Foro_Hub.controller;

import com.forohub.Foro_Hub.domain.curso.Curso;
import com.forohub.Foro_Hub.domain.curso.CursoRepository;
import com.forohub.Foro_Hub.domain.topico.DatosActualizarTopico;
import com.forohub.Foro_Hub.domain.topico.DatosListadoTopico;
import com.forohub.Foro_Hub.domain.topico.DatosRegistroTopico;
import com.forohub.Foro_Hub.domain.topico.DatosRespuestaTopico;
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
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Tópicos", description = "CRUD de tópicos del foro")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public TopicoController(TopicoRepository topicoRepository,
                            UsuarioRepository usuarioRepository,
                            CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @PostMapping
    @Operation(summary = "Registrar tópico", description = "Crea un nuevo tópico. No permite duplicados (mismo título y mensaje)")
    @ApiResponse(responseCode = "201", description = "Tópico creado")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o tópico duplicado")
    public ResponseEntity<DatosRespuestaTopico> registrar(
            @RequestBody @Valid DatosRegistroTopico datos,
            UriComponentsBuilder uriBuilder) {

        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().build();
        }

        Usuario autor = usuarioRepository.getReferenceById(datos.autorId());
        Curso curso = cursoRepository.getReferenceById(datos.cursoId());

        Topico topico = new Topico(datos, autor, curso);
        topicoRepository.save(topico);

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosRespuestaTopico(topico));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tópico")
    @ApiResponse(responseCode = "200", description = "Tópico actualizado")
    @ApiResponse(responseCode = "404", description = "Tópico no encontrado")
    public ResponseEntity<DatosRespuestaTopico> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTopico datos) {

        var optional = topicoRepository.findById(id);
        if (!optional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        if (topicoRepository.existsByTituloAndMensajeAndIdNot(datos.titulo(), datos.mensaje(), id)) {
            return ResponseEntity.badRequest().build();
        }

        Usuario autor = usuarioRepository.getReferenceById(datos.autorId());
        Curso curso = cursoRepository.getReferenceById(datos.cursoId());

        Topico topico = optional.get();
        topico.actualizar(datos, autor, curso);

        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tópico")
    @ApiResponse(responseCode = "204", description = "Tópico eliminado")
    @ApiResponse(responseCode = "404", description = "Tópico no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        var optional = topicoRepository.findById(id);
        if (!optional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalle de tópico")
    @ApiResponse(responseCode = "200", description = "Tópico encontrado")
    @ApiResponse(responseCode = "404", description = "Tópico no encontrado")
    public ResponseEntity<DatosRespuestaTopico> detalle(@PathVariable Long id) {
        return topicoRepository.findById(id)
                .map(t -> ResponseEntity.ok(new DatosRespuestaTopico(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Listar tópicos", description = "Listado paginado. Filtra opcionalmente por nombre de curso y año")
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable pageable) {

        Page<DatosListadoTopico> page = topicoRepository
                .findAllWithFilters(curso, anio, pageable)
                .map(DatosListadoTopico::new);

        return ResponseEntity.ok(page);
    }
}
