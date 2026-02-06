package com.aleshra.foro.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosRespuestaTopico(
        @NotNull Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        //@NotNull Long autorId,
        @NotNull LocalDateTime fechaCreacion,
        @NotNull Boolean status,
        @NotBlank String autor,
        @NotBlank String curso

) {
}
