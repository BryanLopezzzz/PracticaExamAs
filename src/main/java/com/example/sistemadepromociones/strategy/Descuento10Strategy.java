package com.example.sistemadepromociones.strategy;

public class Descuento10Strategy implements PromocionStrategy {
    @Override
    public double calcularRegalia(double precioUnitario, int cantidad) {
        double subtotal = precioUnitario * cantidad;
        if (subtotal > 5000) {
            return subtotal * 0.10;  // 10% de descuento
        }
        return 0;
    }
}
