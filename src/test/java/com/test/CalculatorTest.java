package com.test;

import org.junit.Test;
import org.junit.Assert;

public class CalculatorTest {

    private Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        Assert.assertEquals(3, calc.add(1, 2));
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(1, calc.subtract(3, 2));
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(2, calc.divide(6, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZero() {
        calc.divide(10, 0);
    }
}