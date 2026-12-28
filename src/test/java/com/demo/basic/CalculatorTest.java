package com.demo.basic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    // 每个测试方法执行前，先初始化被测对象
    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("测试除法: 除数为0应抛出异常")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }

    @Test
    @DisplayName("测试除法: 正常整除")
    void testDivideNormal() {
        assertEquals(2, calculator.divide(10, 5));
    }

    @Test
    @DisplayName("测试加法: 正数相加")
    void testAddPositive() {
        assertEquals(3, calculator.add(1, 2));
    }

    @Test
    @DisplayName("测试乘法: 零乘任何数为零")
    void testMultiplyByZero() {
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    @DisplayName("测试减法: 负数结果")
    void testSubtractNegative() {
        assertEquals(-1, calculator.subtract(1, 2));
    }
}
