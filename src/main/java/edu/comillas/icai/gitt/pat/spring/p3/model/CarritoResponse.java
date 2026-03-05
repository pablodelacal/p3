package edu.comillas.icai.gitt.pat.spring.p3.model;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import java.util.List;

public record CarritoResponse(
        Long id,
        String idCarrito,
        String idUsuario,   // Añadido según el objetivo
        String correoUsuario,
        double totalPrecio,
        List<LineaResponse> lineas // Añadimos la lista de productos
) {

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