package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Libro;
import com.example.demo.service.LibroService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    public LibroService libroService;

    @GetMapping
    public List<Libro> getAllPeliculas() {
        return libroService.getAllLibros();
    }

    @GetMapping("/{id}")
    public Optional<Libro> getPeliculaById(@PathVariable Long id) {
        return libroService.getLibroById(id);
    }

    @PostMapping("")
    public String postMethodName(@RequestBody Libro libro) {
        libroService.createLibro(libro);
        return "Libro guardado correctamente";
    }
    
    @PutMapping("/{id}")
    public Libro putMethodName(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.updateLibro(id, libro);
    }
    
    
    

}
