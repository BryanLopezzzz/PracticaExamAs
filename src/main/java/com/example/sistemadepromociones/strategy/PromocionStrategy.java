package com.example.sistemadepromociones.strategy;

public interface PromocionStrategy {
    // Recibe precio unitario y cantidad, devuelve el monto de la regalía
    double calcularRegalia(double precioUnitario, int cantidad);
}
