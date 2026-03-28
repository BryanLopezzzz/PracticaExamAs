package com.example.sistemadepromociones.service;


import com.example.sistemadepromociones.model.Cliente;
import com.example.sistemadepromociones.model.DetalleFactura;
import com.example.sistemadepromociones.model.Producto;
import com.example.sistemadepromociones.repository.DetalleFacturaRepository;
import com.example.sistemadepromociones.strategy.Descuento10Strategy;
import com.example.sistemadepromociones.strategy.DosPorTresStrategy;
import com.example.sistemadepromociones.strategy.PromocionStrategy;
import com.example.sistemadepromociones.strategy.SinPromocionStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleFacturaService {

    @Autowired
    private DetalleFacturaRepository detalleRepo;

    public List<DetalleFactura> obtenerPorClienteId(Long clienteId) {
        return detalleRepo.findByClienteId(clienteId);
    }

    public void guardar(DetalleFactura d) {
        detalleRepo.save(d);
    }

    public void eliminarPorId(Long id) {
        detalleRepo.deleteById(id);
    }

    public Optional<DetalleFactura> buscarPorClienteYProducto(Cliente c, Producto p) {
        return detalleRepo.findByClienteAndProducto(c, p);
    }

    // ⭐ STRATEGY — decide qué regla aplicar según la promoción del producto
    public double calcularRegalia(DetalleFactura detalle) {
        String tipo = detalle.getProducto().getPromocion().getTipoEstrategia();

        PromocionStrategy strategy = switch (tipo) {
            case "DESCUENTO_10" -> new Descuento10Strategy();
            case "DOS_X_TRES"   -> new DosPorTresStrategy();
            default              -> new SinPromocionStrategy();
        };

        return strategy.calcularRegalia(
                detalle.getProducto().getPrecio(),
                detalle.getCantidad()
        );
    }
}

