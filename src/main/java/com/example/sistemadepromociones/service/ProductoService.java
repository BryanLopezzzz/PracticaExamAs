package com.example.sistemadepromociones.service;


import com.example.sistemadepromociones.model.Categoria;
import com.example.sistemadepromociones.model.Producto;
import com.example.sistemadepromociones.repository.CategoriaRepository;
import com.example.sistemadepromociones.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Producto buscarPorId(String id) {
        return productoRepository.findById(id).orElse(null);
    }

    public List<Producto> buscarPorCategoria(String codigoCategoria) {
        Categoria cat = categoriaRepository.findById(codigoCategoria).orElse(null);
        if (cat != null) {
            return productoRepository.findByCategoria(cat);
        }
        return new ArrayList<>();
    }
}

