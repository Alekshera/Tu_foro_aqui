package com.aleshra.foro.domain;

import jakarta.validation.constraints.NotBlank;


import java.time.LocalDateTime;

public record DatosRegistroTema(
                                @NotBlank String titulo,
                                @NotBlank String mensaje,

                               //Boolean status,
                                @NotBlank String autor,
                                @NotBlank String curso
) {
}
