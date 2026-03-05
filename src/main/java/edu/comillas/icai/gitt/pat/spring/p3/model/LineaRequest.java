package edu.comillas.icai.gitt.pat.spring.p3.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

//Cuando el usuario quiere añadir algo al carro,
// usa este modelo.
// Solo pide lo que el usuario sabe: qué compra y cuánto y por cuánto dinero.

public record LineaRequest(
        @NotBlank
        String idArticulo,
        @NotBlank
        Integer unidades,
        @NotBlank
        Double precioUnitario
) {}
