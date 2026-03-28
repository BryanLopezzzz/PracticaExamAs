package com.example.sistemadepromociones.repository;

import com.example.sistemadepromociones.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, String> {
    // los métodos base (findAll, findById, save, delete) son suficientes
}

