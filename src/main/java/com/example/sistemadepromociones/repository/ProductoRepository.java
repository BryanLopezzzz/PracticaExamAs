package com.example.sistemadepromociones.repository;


import com.example.sistemadepromociones.model.Categoria;
import com.example.sistemadepromociones.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, String> {
    // JPA genera el SQL automáticamente por el nombre del método
    List<Producto> findByCategoria(Categoria categoria);
}
