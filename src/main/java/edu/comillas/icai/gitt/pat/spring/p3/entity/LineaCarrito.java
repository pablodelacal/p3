package edu.comillas.icai.gitt.pat.spring.p3.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
public class LineaCarrito {

    //Creo el atributo primario.
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    //Los demás atributos, en columnas.
    //idArticulo
    @Column(nullable = false, unique = true)
    public String idArticulo;

    //precioUnitario
    @Column(nullable = false)
    public double precioUnitario;

    //unidades
    @Column(nullable = false)
    public long unidades;

    //costeLinea
    @Column(nullable = false)
    public double costeLinea;

    @ManyToOne @OnDelete(action = OnDeleteAction.CASCADE) public Carrito carrito;
}