package edu.course.lab03;

import java.util.Objects;

public class PriceCalculator {
    private DiscountPolicy policy;

    public PriceCalculator(DiscountPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "DiscountPolicy must not be null");
    }

    public void setPolicy(DiscountPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "DiscountPolicy must not be null");
    }

    public double calculate(double price) {
        return policy.apply(price);
    }
}