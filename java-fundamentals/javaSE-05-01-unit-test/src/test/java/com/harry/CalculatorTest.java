package com.harry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 我们要测试的类是:Calculator, 对应的测试用例起名: CalculatorTest
 */
class CalculatorTest {
    // 编写单元测试方法
    // 单元测试方法编写规范: void testXxx(){}
    @Test
    void testAdd() {
        Calculator calculator = new Calculator();
        // 实际调用该方法时返回的结果叫做实际执行结果
        int result = calculator.add(2, 3);
        // 你的预期执行结果是什么？5
        // 添加断言机制（当实际值和期望值相等的时候，表示测试通过）
        assertEquals(5, result);
    }
}
