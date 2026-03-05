package edu.comillas.icai.gitt.pat.spring.p3.service;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import edu.comillas.icai.gitt.pat.spring.p3.entity.LineaCarrito;
import edu.comillas.icai.gitt.pat.spring.p3.model.*;
import edu.comillas.icai.gitt.pat.spring.p3.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {
    @Autowired CarritoRepository carritoRepository;
    @Autowired LineaCarritoRepository lineaRepository;

    // Método para convertir entidad a respuesta
    public CarritoResponse getResponse(Carrito carrito) {
        List<LineaCarrito> lineasBD = lineaRepository.findAllByCarrito(carrito);
        List<LineaResponse> lineasRes = new ArrayList<>();

        for (LineaCarrito lc : lineasBD) {
            lineasRes.add(LineaResponse.fromLineaCarrito(lc));
        }
        return CarritoResponse.fromCarrito(carrito, lineasRes);
    }

    public CarritoResponse addLinea(String correo, LineaRequest request) {
        // 1. Buscamos el carro por correo
        Carrito carrito = carritoRepository.findByCorreoUsuario(correo);

        // 2. Si no existe, lo creamos vacío
        if (carrito == null) {
            carrito = new Carrito();
            carrito.correoUsuario = correo;
            carrito.idUsuario = "U-" + correo;
            carrito.totalPrecio = 0.0;
            carrito = carritoRepository.save(carrito);
        }

        // 3. Creamos la línea y calculamos el coste a mano
        LineaCarrito linea = new LineaCarrito();
        linea.idArticulo = request.idArticulo();
        linea.unidades = request.unidades();
        linea.precioUnitario = request.precioUnitario();
        linea.costeLinea = request.unidades() * request.precioUnitario(); // Unidades * Precio
        linea.carrito = carrito;
        lineaRepository.save(linea);

        // 4. Actualizamos el total del carro
        carrito.totalPrecio += linea.costeLinea;
        return getResponse(carritoRepository.save(carrito));
    }

    public void deleteLinea(Long id) {
        LineaCarrito linea = lineaRepository.findById(id).orElse(null);
        if (linea != null) {
            Carrito c = linea.carrito;
            c.totalPrecio -= linea.costeLinea; // Restamos antes de borrar
            carritoRepository.save(c);
            lineaRepository.delete(linea);
        }
    }
}