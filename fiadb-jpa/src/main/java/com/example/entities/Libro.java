package com.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;


@Entity
@Table(name = "libros")
@Getter
@Setter
@NamedQueries({
        @NamedQuery(name = "libros",
        query ="select l from Libro l")
        })

public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Long id;
    @Column(name = "titulo", length = 150, nullable = false)
    private String titulo;

    private int añoPub;

    @ManyToOne(fetch = FetchType. LAZY)
    @JoinColumn(name="autor id")
    private Autor autor;

    @ManyToOne(fetch = FetchType. LAZY)
    @JoinColumn(name="categoria id")
    private Categoria categoria;}
