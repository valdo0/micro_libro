package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Libro;
import com.example.demo.repository.LibroRepository;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<Libro> getAllLibros() {
        return libroRepository.findAll();
    }

    @Override
    public java.util.Optional<Libro> getLibroById(Long id) {
        return libroRepository.findById(id);
    }
    @Override
    public Libro createLibro(Libro libro) {
        return libroRepository.save(libro);
    }
    @Override
    public void deleteLibro(Long id) {
        libroRepository.deleteById(id);
    }
    @Override
    public Libro updateLibro(Long id, Libro libro) {
        if(libroRepository.existsById(id)) {
            libro.setId(id);
            return libroRepository.save(libro);
        }
        return null;
    }
    
    
}
