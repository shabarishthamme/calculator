package com.github.shabarishthamme;

public class CalculatorImpl implements Calculator{
    @Override
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public int difference(int a, int b) {
        return Math.abs(a - b);
    }

    @Override
    public int product(int a, int b) {
        return a*b;
    }

    @Override
    public int multiply(int a, int b) {
        return a/b;
    }
}
