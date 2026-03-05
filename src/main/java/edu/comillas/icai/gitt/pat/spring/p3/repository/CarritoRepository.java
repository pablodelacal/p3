package edu.comillas.icai.gitt.pat.spring.p3.repository;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import org.springframework.data.repository.CrudRepository;
import java.util.Optional;

// Uso una interfaz que extiende de CrudRepository pq me da gratis los metodos de guardar y buscar
// Spring Data JPA lo gestiona solo y me evita escribir el SQL a mano
public interface CarritoRepository extends CrudRepository<Carrito, Long> {

    // Metodo para buscar un carrito por su ID de negocio (el String)
    Carrito findByIdCarrito(String idCarrito);

    // Metodo para buscar el carrito de un usuario usando su email
    // JPA monta la consulta sola mirando el nombre del metodo
    Carrito findByCorreoUsuario(String correoUsuario);
}