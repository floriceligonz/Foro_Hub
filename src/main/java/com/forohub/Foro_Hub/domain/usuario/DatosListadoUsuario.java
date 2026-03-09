package com.forohub.Foro_Hub.domain.usuario;

public record DatosListadoUsuario(
        Long id,
        String nombre,
        String correoElectronico,
        String login
) {
    public DatosListadoUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getNombre(), usuario.getCorreoElectronico(), usuario.getLogin());
    }
}
