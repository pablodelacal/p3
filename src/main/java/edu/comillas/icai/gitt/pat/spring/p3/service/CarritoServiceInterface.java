package edu.comillas.icai.gitt.pat.spring.p3.service;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import edu.comillas.icai.gitt.pat.spring.p3.model.CarritoResponse;
import edu.comillas.icai.gitt.pat.spring.p3.model.LineaRequest;

public interface CarritoServiceInterface {
    // Para ver el carrito
    CarritoResponse profile(Carrito carrito);

    // Para añadir un producto al carro
    CarritoResponse addLinea(String correo, LineaRequest request);

    // Para quitar un producto
    void deleteLinea(Long idLinea);
}