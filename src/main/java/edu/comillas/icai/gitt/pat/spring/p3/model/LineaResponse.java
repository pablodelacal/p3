package edu.comillas.icai.gitt.pat.spring.p3.model;

import edu.comillas.icai.gitt.pat.spring.p3.entity.LineaCarrito;

// Uso un record pq para devolver datos de la API es lo más simple
public record LineaResponse(
        Long id,
        String idArticulo,
        long unidades,
        double costeLinea
) {

    // Método estático para pasar de la Entidad de la BBDD al modelo de respuesta (JSON)
    public static LineaResponse fromLineaCarrito(LineaCarrito linea) {
        return new LineaResponse(
                linea.id,           // El ID de la tabla para poder borrar la linea luego por su ruta
                linea.idArticulo,
                linea.unidades,
                linea.costeLinea    // Este ya viene calculado del servicio, el cliente solo lo lee
        );
    }
}