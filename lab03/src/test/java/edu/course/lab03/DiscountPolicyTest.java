package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {

    @Test
    void noDiscountReturnsOriginalPrice() {
        DiscountPolicy policy = new NoDiscount();
        assertEquals(150.0, policy.apply(150.0), 1e-9);
    }

    @Test
    void percentDiscountTwentyPercentOnHundredGivesEighty() {
        DiscountPolicy policy = new PercentDiscount(20.0);
        assertEquals(80.0, policy.apply(100.0), 1e-9);
    }

    @Test
    void negativePriceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new NoDiscount().apply(-1.0));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(10.0).apply(-1.0));
    }

    @Test
    void invalidPercentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-5.0));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(105.0));
    }

    @Test
    void priceCalculatorSwitchesPolicyWithoutChangingCalculator() {
        PriceCalculator calculator = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculator.calculate(100.0), 1e-9);

        calculator.setPolicy(new PercentDiscount(20.0));
        assertEquals(80.0, calculator.calculate(100.0), 1e-9);
    }
}