package edu.comillas.icai.gitt.pat.spring.p3.model;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import java.util.List;

// Uso un record pq es una clase simple para devolver datos en la API (JSON)
public record CarritoResponse(
        Long id,
        String idCarrito,
        String idUsuario,
        String correoUsuario,
        double totalPrecio,
        List<LineaResponse> lineas // Lista de las lineas que lleva el carrito
) {

    // Metodo estatico para pasar de la Entidad (BBDD) al Response (lo que ve el cliente)
    public static CarritoResponse fromCarrito(Carrito carrito, List<LineaResponse> lineas) {
        return new CarritoResponse(
                carrito.id,
                carrito.idCarrito,
                carrito.idUsuario,
                carrito.correoUsuario,
                carrito.totalPrecio,
                lineas
        );
    }
}