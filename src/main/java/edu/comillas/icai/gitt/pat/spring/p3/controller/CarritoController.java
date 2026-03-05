package edu.comillas.icai.gitt.pat.spring.p3.controller;

import edu.comillas.icai.gitt.pat.spring.p3.model.*;
import edu.comillas.icai.gitt.pat.spring.p3.service.CarritoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito") // Para que todas las rutas empiecen igual
public class CarritoController {

    @Autowired CarritoService carritoService;

    // POST para añadir línea
    @PostMapping("/lineas")
    @ResponseStatus(HttpStatus.CREATED)
    public CarritoResponse addLinea(@Valid @RequestBody LineaRequest request, @RequestParam String correo) {
        return carritoService.addLinea(correo, request);
    }

    // DELETE para borrar línea por ID
    @DeleteMapping("/lineas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLinea(@PathVariable Long id) {
        carritoService.deleteLinea(id);
    }
}