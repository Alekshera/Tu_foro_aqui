package com.aleshra.foro.controller;


import com.aleshra.foro.domain.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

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

    @GetMapping
    public ResponseEntity<Page<DatosListadoTema>> listadoTema(@PageableDefault(size = 10) Pageable paginacion) {
        // 1. Obtenemos la página de entidades desde el repositorio
        // 2. Usamos .map() sobre el objeto Page para convertir cada Topico en DatosListadoTema
        Page<DatosListadoTema> page = topicoRepository.findAll(paginacion).map(DatosListadoTema::new);

        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosListadoTema>retornaDatosTema (@PathVariable Long id){
        var topico = topicoRepository.getReferenceById(id);
        //.orElseTrow(() -> new EntityNotFoundException("Tópico no encontrado"));
        return ResponseEntity.ok(new DatosListadoTema(topico));
    }

    @PutMapping("/{id}") // Agregamos el path variable en el mapping
    @Transactional
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        // 1. Usamos findById que devuelve un Optional<Topico>
        Optional<Topico> topicoOptional = topicoRepository.findById(id);
        // 2. Integramos la verificación isPresent()
        if (topicoOptional.isPresent()) {
            Topico topico = topicoOptional.get();
            // 3. Actualizamos los datos
            topico.actualizarTopico(datos);
            // 4. Retornamos la respuesta con el DTO (Cambiamos void por ResponseEntity)
            return ResponseEntity.ok(new DatosListadoTema(topico));
        }
        // 5. Manejo en caso de que no exista
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping ("/{id}")
    @Transactional

    public ResponseEntity borrarTopico(@PathVariable Long id){
        Optional<Topico> topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isPresent()) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


    /*{
    Topico topico = topicoRepository.getReferenceById(id);
    var datosTema = new DatosListadoTema(topico.getId(), topico.getTitulo(), topico.getMensaje(),
            topico.getFechaCreacion(),topico.isStatus(), topico.getAutor(), topico.getCurso());
        return ResponseEntity.ok(datosTema);*/

    }


