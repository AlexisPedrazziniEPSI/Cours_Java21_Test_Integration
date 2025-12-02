package com.testunitairevitis.cours.test.unitaire;

import org.springframework.stereotype.Service;

@Service
public class DiscountService {
    public double calculateDiscount(double price) {
        if (price > 100) {
            return price * 0.10;
        }
        return 0;
    }
}