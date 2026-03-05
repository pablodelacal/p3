package edu.comillas.icai.gitt.pat.spring.p3.repository;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import org.springframework.data.repository.CrudRepository;
import java.util.Optional;

public interface CarritoRepository extends CrudRepository<Carrito, Long> {
    Carrito findByIdCarrito(String idCarrito);
    Carrito findByCorreoUsuario(String correoUsuario);
}