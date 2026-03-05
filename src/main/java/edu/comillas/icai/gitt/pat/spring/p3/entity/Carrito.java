package edu.comillas.icai.gitt.pat.spring.p3.entity;

import jakarta.persistence.*;

// Uso @Entity pq esta clase se mapea con una tabla de la BBDD
@Entity
public class Carrito {

    // El @Id es para la PK y con IDENTITY dejamos que la BBDD gestione el numero
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    // Con @Column(nullable = false) nos aseguramos de que el campo no sea nulo en la tabla

    @Column(nullable = false, unique = true)
    public String idUsuaio;

    @Column(nullable = false, unique = true)
    public String idCarrito;

    @Column(nullable = false, unique = true)
    public String idUsuario;

    @Column(nullable = false)
    public String correoUsuario;

    // Como es un double, se guarda tal cual como valor numerico en la columna
    @Column(nullable = false)
    public double totalPrecio;

}