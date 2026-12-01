package com.museo.louvre.dto;

import jakarta.validation.constraints.*;

public record Cantidad(@NotNull @Min(1) @Max(20) Integer cantidad) {
}
