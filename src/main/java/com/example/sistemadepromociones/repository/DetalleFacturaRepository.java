package com.example.sistemadepromociones.repository;

import com.example.sistemadepromociones.model.Cliente;
import com.example.sistemadepromociones.model.DetalleFactura;
import com.example.sistemadepromociones.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DetalleFacturaRepository extends JpaRepository<DetalleFactura, Long> {
    List<DetalleFactura> findByClienteId(Long clienteId);
    Optional<DetalleFactura> findByClienteAndProducto(Cliente c, Producto p);
}
