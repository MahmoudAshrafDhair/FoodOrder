package com.example.firstproject;

public class OrderCalculator {
    static final double DELIVERY_FEE = 5.0;

    static double total(double subtotal) {
        return subtotal + DELIVERY_FEE;
    }
}
