package com.example.sistemadepromociones.repository;


import com.example.sistemadepromociones.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromocionRepository extends JpaRepository<Promocion, String> {
}
