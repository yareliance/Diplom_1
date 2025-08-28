package praktikum;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class IngredientTypeTest {

    @Test
    void testEnumValues() {
        // Проверяем, что перечисление содержит все ожидаемые значения
        IngredientType[] values = IngredientType.values();

        assertEquals(2, values.length, "Должно быть 2 типа ингредиентов");

        assertTrue(
                Arrays.asList(values).contains(IngredientType.SAUCE),
                "Должен присутствовать тип SAUCE"
        );

        assertTrue(
                Arrays.asList(values).contains(IngredientType.FILLING),
                "Должен присутствовать тип FILLING"
        );
    }

    @Test
    void testToString() {
        // Проверяем корректность метода toString()
        assertEquals(
                "SAUCE",
                IngredientType.SAUCE.toString(),
                "Метод toString() должен возвращать правильное название"
        );

        assertEquals(
                "FILLING",
                IngredientType.FILLING.toString(),
                "Метод toString() должен возвращать правильное название"
        );
    }

    @Test
    void testValueOf() {
        // Проверяем метод valueOf()
        assertEquals(
                IngredientType.SAUCE,
                IngredientType.valueOf("SAUCE"),
                "Метод valueOf() должен возвращать правильный тип"
        );

        assertEquals(
                IngredientType.FILLING,
                IngredientType.valueOf("FILLING"),
                "Метод valueOf() должен возвращать правильный тип"
        );

        // Проверяем обработку неверного значения
        assertThrows(
                IllegalArgumentException.class,
                () -> IngredientType.valueOf("INVALID"),
                "Должен выбрасываться исключение при неверном значении"
        );
    }
}