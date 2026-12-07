package hello;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorServiceTest {

    private final CalculatorService calculator = new CalculatorService();

    // Тест, що проходить: 1+1 = 2
    @Test
    void onePlusOneEqualsTwo() {
        assertEquals(2.0, calculator.calculate("1+1"));
    }

    // Тест, що проходить: перевірка пріоритету операцій
    @Test
    void priorityOfOperations() {
        assertEquals(6.0, calculator.calculate("2+2*2"));
    }

    // Тест, що завжди падає: 5-1 насправді дорівнює 4, а не 2
//    @Test
//    void fiveMinusOneEqualsTwo() {
//        assertEquals(2.0, calculator.calculate("5-1"));
//    }
}