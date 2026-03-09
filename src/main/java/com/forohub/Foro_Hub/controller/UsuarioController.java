package com.forohub.Foro_Hub.controller;

import com.forohub.Foro_Hub.domain.usuario.DatosActualizarUsuario;
import com.forohub.Foro_Hub.domain.usuario.DatosListadoUsuario;
import com.forohub.Foro_Hub.domain.usuario.DatosRegistroUsuario;
import com.forohub.Foro_Hub.domain.usuario.DatosRespuestaUsuario;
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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuarios", description = "Registro y gestión de usuarios del foro")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario. No requiere autenticación (registro público)")
    @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<DatosRespuestaUsuario> registrar(
            @RequestBody @Valid DatosRegistroUsuario datos,
            UriComponentsBuilder uriBuilder) {

        String contrasenaEncriptada = passwordEncoder.encode(datos.contrasena());
        Usuario usuario = new Usuario(datos, contrasenaEncriptada);
        usuarioRepository.save(usuario);

        URI uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosRespuestaUsuario(usuario));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Actualizar usuario", description = "Actualiza nombre y/o correo electrónico")
    @ApiResponse(responseCode = "200", description = "Usuario actualizado")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    public ResponseEntity<DatosRespuestaUsuario> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarUsuario datos) {

        var optional = usuarioRepository.findById(id);
        if (!optional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuario = optional.get();
        usuario.actualizar(datos);

        return ResponseEntity.ok(new DatosRespuestaUsuario(usuario));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Eliminar usuario")
    @ApiResponse(responseCode = "204", description = "Usuario eliminado")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Detalle de usuario")
    @ApiResponse(responseCode = "200", description = "Usuario encontrado")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    public ResponseEntity<DatosRespuestaUsuario> detalle(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(u -> ResponseEntity.ok(new DatosRespuestaUsuario(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Listar usuarios", description = "Listado paginado de todos los usuarios")
    public ResponseEntity<Page<DatosListadoUsuario>> listar(
            @PageableDefault(size = 10, sort = "nombre") Pageable pageable) {

        Page<DatosListadoUsuario> page = usuarioRepository.findAll(pageable)
                .map(DatosListadoUsuario::new);
        return ResponseEntity.ok(page);
    }
}
