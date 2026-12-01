package com.museo.louvre.dto;

import com.museo.louvre.entity.CodigoRol;
import jakarta.validation.constraints.*;

public record FormUsuario(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Email @Size(max = 254) String correo,
        @NotNull CodigoRol rol,
        @Size(max = 72) String password) {
}
