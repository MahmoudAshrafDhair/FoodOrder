package com.example.firstproject;

public class OrderCalculator {
    static final double DELIVERY_FEE = 5.0;

    static double total(double subtotal) {
        if(subtotal <= 0){
            return 0;
        }
        return subtotal + DELIVERY_FEE;
    }
}
