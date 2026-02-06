package com.aleshra.foro.controller;


import com.aleshra.foro.domain.DatosRegistroTema;
import com.aleshra.foro.domain.DatosRespuestaTopico;
import com.aleshra.foro.domain.Topico;
import com.aleshra.foro.domain.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController

@RequestMapping("/topicos")

public class ControllerTopico {

    @Autowired
    private TopicoRepository topicoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> registrarTema(
            @RequestBody @Valid DatosRegistroTema datosRegistroTema,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        Topico topico = topicoRepository.save(new Topico(datosRegistroTema));

        DatosRespuestaTopico datosRespuestaTopico = new DatosRespuestaTopico(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.isStatus(),
                topico.getAutor(),
                topico.getCurso()
        );

        URI url = uriComponentsBuilder
                .path("/topicos/{id}")
                .buildAndExpand(topico.getId())
                .toUri();

        return ResponseEntity.created(url).body(datosRespuestaTopico);
    }


}