package com.example.sistemadepromociones.strategy;

public class DosPorTresStrategy implements PromocionStrategy {
    @Override
    public double calcularRegalia(double precioUnitario, int cantidad) {
        // Por cada 2 que pagás, 1 es gratis
        int productosGratis = cantidad / 2;
        return productosGratis * precioUnitario;
    }
}
