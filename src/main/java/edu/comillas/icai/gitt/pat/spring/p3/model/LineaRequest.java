package edu.comillas.icai.gitt.pat.spring.p3.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

// Este record sirve para pillar los datos que nos manda el cliente por el Body del POST
// Se usa en la API REST pq es un objeto de datos simple e inmutable
public record LineaRequest(
        @NotBlank(message = "El id del articulo no puede estar vacio")
        String idArticulo,

        @NotNull(message = "Hay que poner cuantas unidades")
        @Min(value = 1, message = "Al menos hay que comprar 1 unidad")
        Integer unidades,

        @NotNull(message = "El precio es obligatorio")
        Double precioUnitario
) {}