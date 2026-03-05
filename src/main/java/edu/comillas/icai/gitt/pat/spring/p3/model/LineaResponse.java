package edu.comillas.icai.gitt.pat.spring.p3.model;

import edu.comillas.icai.gitt.pat.spring.p3.entity.LineaCarrito;

//Record para enviar la información de una línea al cliente.
public record LineaResponse(
        Long id,
        String idArticulo,
        long unidades,
        double costeLinea
) {

    public static LineaResponse fromLineaCarrito(LineaCarrito linea) {
        return new LineaResponse(
                linea.id,           // ID interno para operaciones DELETE
                linea.idArticulo,   // Nombre/ID del artículo
                linea.unidades,     // Cantidad comprada
                linea.costeLinea    // Total de la línea ya calculado
        );
    }
}