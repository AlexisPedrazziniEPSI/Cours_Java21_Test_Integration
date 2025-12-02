package com.testunitairevitis.cours.test.unitaire;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootConfiguration
@SpringBootTest
class DiscountServiceTests {
    private final DiscountService discountService = new DiscountService();

	@Test
    void DevraitRetournerZeroPourUnPrixBas() {
        double prix = 30;
        double reduc = discountService.calculateDiscount(prix);
        assertEquals(0, reduc, "Le prix est trop bas pour qu'une réduction sois appliqué");
    }

    @Test
    void DevraitRetournerOnzePourUnPrixHaut() {
        double prix = 110;
        double reduc = discountService.calculateDiscount(prix);
        assertEquals(11, reduc, "Le prix est trop bas pour qu'une réduction sois appliqué");
    }
}
