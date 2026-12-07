package hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

@SpringBootApplication
@RestController
public class Application {

	private final CalculatorService calculator;

	public Application(CalculatorService calculator) {
		this.calculator = calculator;
	}

	// Головна сторінка: поле вводу виразу, кнопка і результат
	@GetMapping(value = "/", produces = "text/html;charset=UTF-8")
	public String home(@RequestParam(required = false) String expr) {
		String value = expr == null ? "" : HtmlUtils.htmlEscape(expr);
		String result = "";
		if (expr != null && !expr.isBlank()) {
			try {
				result = "Результат: " + calculator.format(calculator.calculate(expr));
			} catch (Exception e) {
				result = "Помилка: некоректний вираз";
			}
		}
		return """
                <!DOCTYPE html>
                <html lang="uk">
                <head><meta charset="UTF-8"><title>Калькулятор</title></head>
                <body style="font-family: Arial; margin: 40px;">
                  <h1>Калькулятор</h1>
                  <form method="get" action="/">
                    <input type="text" name="expr" value="%s"
                           placeholder="Наприклад: 2+2*2" style="font-size: 18px;">
                    <button type="submit" style="font-size: 18px;">Обчислити</button>
                  </form>
                  <h2>%s</h2>
                </body>
                </html>
                """.formatted(value, result);
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}