package com.example.sistemadepromociones.component;


import com.example.sistemadepromociones.model.*;
import com.example.sistemadepromociones.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ClienteRepository clienteRepository;
    private final CategoriaRepository categoriaRepository;
    private final PromocionRepository promocionRepository;
    private final ProductoRepository productoRepository;
    private final DetalleFacturaRepository detalleRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(ClienteRepository clienteRepository,
                      CategoriaRepository categoriaRepository,
                      PromocionRepository promocionRepository,
                      ProductoRepository productoRepository,
                      DetalleFacturaRepository detalleRepository,
                      PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.categoriaRepository = categoriaRepository;
        this.promocionRepository = promocionRepository;
        this.productoRepository = productoRepository;
        this.detalleRepository = detalleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // ── Clientes ──
        if (clienteRepository.count() == 0) {
            Cliente c1 = new Cliente("maria", passwordEncoder.encode("1234"),
                    "María", "González");
            Cliente c2 = new Cliente("pedro", passwordEncoder.encode("abcd"),
                    "Pedro", "Pérez");
            clienteRepository.saveAll(List.of(c1, c2));
        }

        // ── Promociones y Productos (solo si está vacío) ──
        if (promocionRepository.count() == 0) {

            // Promociones
            Promocion sinPromo = new Promocion("P1", "Sin Promoción",   "SIN_PROMOCION");
            Promocion desc10   = new Promocion("P2", "Descuento 10%",   "DESCUENTO_10");
            Promocion dosXtres = new Promocion("P3", "2 x 3",           "DOS_X_TRES");
            promocionRepository.saveAll(List.of(sinPromo, desc10, dosXtres));

            // Categorías
            Categoria lacteos = new Categoria("C1", "Lácteos");
            Categoria granos  = new Categoria("C2", "Granos");
            Categoria carnes  = new Categoria("C3", "Carnes");
            categoriaRepository.saveAll(List.of(lacteos, granos, carnes));

            // Productos
            productoRepository.saveAll(List.of(
                    new Producto("001", "Leche Dos Pinos 1L",   850,  lacteos, sinPromo),
                    new Producto("002", "Queso Turrialba 250g", 3200, lacteos, desc10),
                    new Producto("003", "Arroz Tío Pelón 1kg",  600,  granos,  dosXtres),
                    new Producto("004", "Frijoles Cuétara 1kg", 750,  granos,  sinPromo),
                    new Producto("005", "Pechuga de Pollo 1kg", 2800, carnes,  desc10),
                    new Producto("006", "Carne Molida 500g",    1900, carnes,  dosXtres)
            ));
        }

        // ── Detalle inicial para maria ──
        var mariaOpt = clienteRepository.findByLogin("maria");
        if (mariaOpt.isPresent() && detalleRepository.count() == 0) {
            Cliente maria = mariaOpt.get();
            List<Producto> prods = productoRepository.findAll();
            if (!prods.isEmpty()) {
                detalleRepository.saveAll(List.of(
                        new DetalleFactura(null, maria, prods.get(0), 2),
                        new DetalleFactura(null, maria, prods.get(2), 4)
                ));
            }
        }
    }
}
