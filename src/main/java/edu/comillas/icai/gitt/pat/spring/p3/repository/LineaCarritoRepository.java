package edu.comillas.icai.gitt.pat.spring.p3.repository;

import edu.comillas.icai.gitt.pat.spring.p3.entity.Carrito;
import edu.comillas.icai.gitt.pat.spring.p3.entity.LineaCarrito;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
//iugual q el de antes
public interface LineaCarritoRepository extends CrudRepository<LineaCarrito, Long> {
    List<LineaCarrito> findAllByCarrito(Carrito carrito);
}
