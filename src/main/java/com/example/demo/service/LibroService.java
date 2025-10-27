package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Libro;

public interface LibroService {

    List<Libro>getAllLibros();
    Optional<Libro>getLibroById(Long id);
    Libro createLibro(Libro libro);
    void deleteLibro(Long id);
    Libro updateLibro(Long id, Libro libro);
}
