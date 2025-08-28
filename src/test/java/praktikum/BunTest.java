package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Набор тестов для класса Bun, который проверяет:
 * Названия и цену булочек
 */

class BunTest {

    // Тест названий булочек
    @ParameterizedTest(name = "Тестирование с именем {0} и ценой {1}")
    @CsvSource({
            "black bun, 100",
            "white bun, 200",
            "red bun, 300",
            "test bun, 150",
            ", 50",
            "null, 100",
            "long-long-long-long-long-long-long-long-long-long-long name, 200"
    })
    void testBunCreation(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName(), "Неверное название булочки");
        assertEquals(price, bun.getPrice(), 0.001, "Неверная цена булочки");
    }

    //Тест валидации положительных цен
    @ParameterizedTest(name = "Тестирование с положительной ценой {0}")
    @CsvSource({
            "0.01",
            "1",
            "99",
            "150",
            "123456789.99",
            "3.4E+38" // максимальное значение float
    })
    void testPositivePriceValidation(float price) {
        Bun bun = new Bun("test bun", price);
        assertTrue(price > 0, "Цена должна быть положительной");
        assertEquals(price, bun.getPrice(), 0.001, "Неверное сохранение цены");
    }

    // Тест валидации некорректных цен
    //  В конструкторе класса Bun отсутствует проверка на отрицательные значения и ноль, но цена по идее должна быть > 0
    @ParameterizedTest(name = "Тестирование с некорректной ценой {0}")
    @CsvSource({
            "0",
            "-0.01",
            "-50",
            "'',число",            // пустая строка (используем '', так как CSV требует значения)
            "null",
            "abc",
            "123abc",
            "1.2.3",
            "1e1000",
            "1e-1000",
            "1234567890123456789"
    })
    void testInvalidPriceValidation(String priceStr) {
        assertThrows(IllegalArgumentException.class, () -> {
            try {
                // Пытаемся преобразовать строку в число
                Float price = Float.parseFloat(priceStr);
                new Bun("test bun", price);
            } catch (NumberFormatException e) {
                // Если преобразование не удалось, бросаем исключение
                throw new IllegalArgumentException("Некорректный формат цены", e);
            }
        }, "Система должна отклонять некорректные значения цены");
    }

}
