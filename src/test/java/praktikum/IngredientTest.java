package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {

    @ParameterizedTest(name = "Тест создания ингредиента: тип={0}, название={1}, цена={2}")
    @CsvSource({
            "SAUCE,ketchup,200",
            "FILLING,cheese,150",
            "SAUCE,mayonnaise,180",
            "FILLING,beef,300"
    })
    void testIngredientCreation(
            IngredientType type,
            String name,
            float price
    ) {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals(type, ingredient.getType(), "Неверный тип ингредиента");
        assertEquals(name, ingredient.getName(), "Неверное название ингредиента");
        assertEquals(price, ingredient.getPrice(), 0.001, "Неверная цена ингредиента");
    }

    @ParameterizedTest(name = "Тест проверки цены ингредиента: цена={0}")
    @CsvSource({
            "0",
            "100",
            "500",
            "-100",
            "0.99"
    })
    void testPriceValidation(float price) {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "test filling", price);
        assertEquals(price, ingredient.getPrice(), 0.001, "Цена не соответствует ожидаемой");
    }

    @ParameterizedTest(name = "Тест проверки названия ингредиента: название={0}")
    @CsvSource({
            "empty",
            "очень длинное название для теста",
            "1234567890",
            "special!@#$%^&*()"
    })
    void testNameValidation(String name) {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, name, 100);
        assertEquals(name, ingredient.getName(), "Название не соответствует ожидаемому");
    }

}