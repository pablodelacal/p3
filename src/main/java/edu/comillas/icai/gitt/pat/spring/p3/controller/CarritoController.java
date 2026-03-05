package edu.comillas.icai.gitt.pat.spring.p3.controller;

import edu.comillas.icai.gitt.pat.spring.p3.model.*;
import edu.comillas.icai.gitt.pat.spring.p3.service.CarritoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// Uso @RestController pq esto es una API REST que devuelve datos crudos (JSON) y no HTML
@RestController
@RequestMapping("/api/carrito") // Para que todas las rutas empiecen igual y sea más limpio
public class CarritoController {

    // Metemos el servicio con DI (Inyección de Dependencias) para no hacer "new" a mano
    @Autowired
    CarritoService carritoService;

    // POST para añadir línea al carrito.
    // Uso @ResponseStatus 201 (Created) pq estamos creando un recurso nuevo
    @PostMapping("/lineas")
    @ResponseStatus(HttpStatus.CREATED)
    public CarritoResponse addLinea(
            @Valid @RequestBody LineaRequest request, // @Valid comprueba las anotaciones del modelo (tipo @NotBlank)
            @RequestParam String correo) {            // Parámetro que viene en la URL tras la "?"

        return carritoService.addLinea(correo, request);
    }

    // Pongo 204 (No Content) pq el borrado ha ido bien pero no hace falta devolver un cuerpo de resp
    @DeleteMapping("/lineas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLinea(@PathVariable Long id) {
        // Llamamos al service tb aquí para que gestione el borrado en la BBDD
        carritoService.deleteLinea(id);
    }
}