package edu.comillas.icai.gitt.pat.spring.p3.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// Otra vez @Entity pq es una tabla de persistencia
@Entity
public class LineaCarrito {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true)
    public String idArticulo;

    @Column(nullable = false)
    public double precioUnitario;

    @Column(nullable = false)
    public long unidades;

    @Column(nullable = false)
    public double costeLinea;

    // Aqui usamos @ManyToOne pq muchas lineas pueden pertenecer a un mismo carrito
    // Metemos OnDelete CASCADE para que si borro el carrito, se borren sus lineas solas
    // y no se quede basura en la BBDD
    @ManyToOne
    @OnDelete(action = OnDeleteAction.CASCADE)
    public Carrito carrito;
}