package com.example.sistemadepromociones.strategy;

public class SinPromocionStrategy implements PromocionStrategy {
    @Override
    public double calcularRegalia(double precioUnitario, int cantidad) {
        return 0;  // no aplica ninguna regalía
    }
}
