package com.example.sistemadepromociones.controller;


import com.example.sistemadepromociones.model.*;
import com.example.sistemadepromociones.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    private final DetalleFacturaService detalleService;

    public ProductoController(ClienteService clienteService,
                              ProductoService productoService,
                              CategoriaService categoriaService,
                              DetalleFacturaService detalleService) {
        this.clienteService   = clienteService;
        this.productoService  = productoService;
        this.categoriaService = categoriaService;
        this.detalleService   = detalleService;
    }

    // ── Ver factura + productos filtrados ──────────────────────
    @GetMapping("/show")
    public String mostrar(@AuthenticationPrincipal UserDetails userDetails,
                          @RequestParam(required = false) String categoria,
                          Model model) {

        Cliente cliente = clienteService.buscarPorLogin(userDetails.getUsername());
        List<DetalleFactura> miFactura =
                detalleService.obtenerPorClienteId(cliente.getId());

        // Calcular totales usando Strategy
        double subtotal = miFactura.stream()
                .mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad())
                .sum();

        double totalRegalias = miFactura.stream()
                .mapToDouble(d -> detalleService.calcularRegalia(d))
                .sum();

        // Filtrar productos por categoría
        List<Producto> productosFiltrados = new ArrayList<>();
        if (categoria != null && !categoria.isEmpty()) {
            productosFiltrados = productoService.buscarPorCategoria(categoria);
        }

        model.addAttribute("miFactura",          miFactura);
        model.addAttribute("categorias",         categoriaService.listarTodas());
        model.addAttribute("productosFiltrados", productosFiltrados);
        model.addAttribute("selectedCategoria",  categoria);
        model.addAttribute("subtotal",           subtotal);
        model.addAttribute("totalRegalias",      totalRegalias);
        model.addAttribute("total",              subtotal - totalRegalias);
        model.addAttribute("username",           userDetails.getUsername());

        return "productos";
    }

    // ── Agregar producto a la factura ──────────────────────────
    @PostMapping("/agregar")
    public String agregar(@RequestParam("productoId") String productoId,
                          @RequestParam("categoriaActual") String categoria,
                          @AuthenticationPrincipal UserDetails userDetails) {

        Cliente cliente = clienteService.buscarPorLogin(userDetails.getUsername());
        Producto producto = productoService.buscarPorId(productoId);

        Optional<DetalleFactura> existente =
                detalleService.buscarPorClienteYProducto(cliente, producto);

        if (existente.isPresent()) {
            // Ya está en la factura → solo aumentar cantidad
            DetalleFactura d = existente.get();
            d.setCantidad(d.getCantidad() + 1);
            detalleService.guardar(d);
        } else {
            // Nuevo → crear detalle
            DetalleFactura nuevo = new DetalleFactura();
            nuevo.setCliente(cliente);
            nuevo.setProducto(producto);
            nuevo.setCantidad(1);
            detalleService.guardar(nuevo);
        }

        return "redirect:/productos/show?categoria=" + categoria;
    }

    // ── Eliminar línea de la factura ───────────────────────────
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        detalleService.eliminarPorId(id);
        return "redirect:/productos/show";
    }

    // ── Redirección base ───────────────────────────────────────
    @GetMapping
    public String redirigir() {
        return "redirect:/productos/show";
    }
}
