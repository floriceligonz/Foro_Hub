package com.forohub.Foro_Hub.domain.usuario;

import jakarta.validation.constraints.Email;

public record DatosActualizarUsuario(
        String nombre,
        @Email String correoElectronico
) {
}
