package hello;

import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

/**
 * Сервіс калькулятора: обчислює математичний вираз з рядка
 * за допомогою зовнішньої бібліотеки exp4j.
 */
@Service
public class CalculatorService {

    // Обчислює вираз виду "2+2*2" або "14/2 -5"
    public double calculate(String expression) {
        return new ExpressionBuilder(expression).build().evaluate();
    }

    // Форматує результат: 6.0 -> "6", 2.5 -> "2.5"
    public String format(double value) {
        if (value == Math.rint(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}