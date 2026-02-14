package com.aleshra.foro.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosListadoTema(Long id,
                                String titulo,
                               String mensaje,
                               //@NotNull Long autorId,
                               LocalDateTime fechaCreacion,
                              // Boolean status,
                               String autor,
                               String curso) {

    public DatosListadoTema (Topico topico){
        this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion(),
                topico.getAutor(), topico.getCurso());
    }

}
