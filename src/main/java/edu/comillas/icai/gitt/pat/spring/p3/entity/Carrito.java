package edu.comillas.icai.gitt.pat.spring.p3.entity;

import jakarta.persistence.*;

@Entity
public class Carrito {

    //Creo el atributo primario.
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    //Los demás atributos, en columnas.

    //idUsuario
    @Column(nullable = false, unique = true)
    public String idUsuaio;

    //idCarrito
    @Column(nullable = false, unique = true)
    public String idCarrito;

    //idCarrito
    @Column(nullable = false, unique = true)
    public String idUsuario;

    //correoUsuario
    @Column(nullable = false)
    public String correoUsuario;

    //totalPrecio
    @Column(nullable = false)
    public double totalPrecio;

}