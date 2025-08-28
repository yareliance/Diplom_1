package praktikum;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Тесты класс для проверки функциональности класса Burger
 */

@ExtendWith(MockitoExtension.class)
class BurgerTest {
    private Burger burger;

    @Mock
    private Bun mockBun; // Мок объекта булочки
    @Mock
    private Ingredient mockSauce; // Мок объекта соуса
    @Mock
    private Ingredient mockFilling; // Мок объекта начинки

    // Инициализация тестового объекта перед каждым тестом
    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    // Тест выбора булочки
    @Test
    void testSetBuns() {
        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun, "Установленная булочка должна соответствовать переданной");
    }

    // Тест добавления ингредиентов
    @ParameterizedTest (name = "Добавление {index} ингредиентов")
    @ValueSource(ints = {1, 2, 3, 4})
    void testAddIngredients(int count) {
        for (int i = 0; i < count; i++) {
            burger.addIngredient(mockSauce);
        }
        assertEquals(count, burger.ingredients.size(), "Размер списка должен соответствовать количеству добавленных ингредиентов");
    }

    // Тест корректного удаления ингредиента
    @Test
    void testRemoveIngredient() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size(), "После удаления должен остаться один ингредиент");
        assertEquals(mockFilling, burger.ingredients.get(0), "Оставшийся ингредиент должен быть правильным");
    }

    // Проверки удаления с некорректным индексом
    @ParameterizedTest (name = "Проверка удаления с индексом {0}")
    @ValueSource(ints = {-1, 10, 100})
    void testRemoveIngredientWithInvalidIndex(int invalidIndex) {
        assertThrows(IndexOutOfBoundsException.class,
                () -> burger.removeIngredient(invalidIndex),
                "Должен выбрасываться IndexOutOfBoundsException при некорректном индексе");
    }

    // Тест перемещения ингредиентов
    @Test
    void testMoveIngredient() {
        // Подготовка тестовых данных
        burger.addIngredient(mockSauce);  // позиция 0
        burger.addIngredient(mockFilling); // позиция 1

        // Сохраняем исходные позиции для проверки
        Ingredient originalFirst = burger.ingredients.get(0);
        Ingredient originalSecond = burger.ingredients.get(1);

        // Проверяем начальное состояние
        assertEquals(originalFirst, mockSauce, "Начальная проверка первого ингредиента");
        assertEquals(originalSecond, mockFilling, "Начальная проверка второго ингредиента");

        // Тестируем перемещение первого элемента на вторую позицию
        burger.moveIngredient(0, 1);

        // Проверяем результат после первого перемещения
        assertEquals(mockFilling, burger.ingredients.get(0), "Проверка позиции 0 после первого перемещения");
        assertEquals(mockSauce, burger.ingredients.get(1), "Проверка позиции 1 после первого перемещения");

        // Возвращаем обратно
        burger.moveIngredient(1, 0);

        // Проверяем результат после возврата
        assertEquals(mockSauce, burger.ingredients.get(0), "Проверка позиции 0 после возврата");
        assertEquals(mockFilling, burger.ingredients.get(1), "Проверка позиции 1 после возврата");

        // Тестируем перемещение второго элемента на первую позицию
        burger.moveIngredient(1, 0);

        // Проверяем результат после второго перемещения
        assertEquals(mockFilling, burger.ingredients.get(0), "Проверка позиции 0 после второго перемещения");
        assertEquals(mockSauce, burger.ingredients.get(1), "Проверка позиции 1 после второго перемещения");

        // Возвращаем обратно
        burger.moveIngredient(0, 1);

        // Финальная проверка
        assertEquals(mockSauce, burger.ingredients.get(0), "Финальная проверка позиции 0");
        assertEquals(mockFilling, burger.ingredients.get(1), "Финальная проверка позиции 1");

        // Проверяем размер списка
        assertEquals(2, burger.ingredients.size(), "Размер списка ингредиентов должен остаться неизменным");
    }

    // Тест расчета цены бургера
    @ParameterizedTest(name = "Тест расчета цены бургера: булочка={0}, соус={1}, начинка={2}")
    @CsvSource({
            "100.0, 200.0, 300.0",
            "50.0, 75.0, 120.0",
            "0.0, 0.0, 0.0",
            "150.0, 250.0, 350.0"
    })
    void testGetPriceWithDifferentPrices(
            float bunPrice,
            float saucePrice,
            float fillingPrice
    ) {
        // Настраиваем возвращаемые значения для моков
        when(mockBun.getPrice()).thenReturn(bunPrice);
        when(mockSauce.getPrice()).thenReturn(saucePrice);
        when(mockFilling.getPrice()).thenReturn(fillingPrice);

        // Устанавливаем булочки и добавляем ингредиенты
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        // Рассчитываем ожидаемую цену
        float expectedPrice = bunPrice * 2 + saucePrice + fillingPrice;

        // Проверяем расчет цены
        assertEquals(
                expectedPrice,
                burger.getPrice(),
                0.001f,
                "Расчет цены должен быть корректным"
        );

        // Проверяем вызовы методов получения цены
        verify(mockBun, times(1)).getPrice();
        verify(mockSauce, times(1)).getPrice();
        verify(mockFilling, times(1)).getPrice();
    }

    // Тест формирования чека
    @Test
    void testGetReceipt() {
        // Настраиваем возвращаемые значения для моков
        when(mockBun.getName()).thenReturn("black bun");
        when(mockSauce.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauce.getName()).thenReturn("hot sauce");
        when(mockFilling.getType()).thenReturn(IngredientType.FILLING);
        when(mockFilling.getName()).thenReturn("sausage");
        when(mockBun.getPrice()).thenReturn(100f);
        when(mockSauce.getPrice()).thenReturn(100f);
        when(mockFilling.getPrice()).thenReturn(300f);

        // Устанавливаем булочки и добавляем ингредиенты
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        // Получаем чек
        String receipt = burger.getReceipt();

        // Проверяем содержимое чека
        assertTrue(receipt.contains("(==== black bun ====)"));
        assertTrue(receipt.contains("= sauce hot sauce ="));
        assertTrue(receipt.contains("= filling sausage ="));
        assertTrue(receipt.contains("Price: 600"));
    }

    // Цены при разном количестве ингредиентов
    @ParameterizedTest (name = "Проверка цены при {index} ингредиентах")
    @ValueSource(ints = {0, 1, 2, 3})
    void testMultipleIngredientsPrice(int ingredientCount) {
        // Настраиваем цены
        when(mockBun.getPrice()).thenReturn(100f);
        when(mockSauce.getPrice()).thenReturn(50f);

        // Устанавливаем булочки
        burger.setBuns(mockBun);

        // Добавляем ингредиенты
        for (int i = 0; i < ingredientCount; i++) {
            burger.addIngredient(mockSauce);
        }

        // Рассчитываем ожидаемую цену
        float expectedPrice = 100f * 2 + 50f * ingredientCount;

        // Проверяем расчет цены
        assertEquals(expectedPrice, burger.getPrice(), 0.0f);
    }

    // Проверка названий ингредиентов в чеке
    @ParameterizedTest (name = "Проверка названия ингредиента {0}")
    @ValueSource(strings = {"cheese", "lettuce", "tomato"})
    void testIngredientNamesInReceipt(String ingredientName) {
        // Настраиваем моки
        when(mockBun.getName()).thenReturn("white bun");
        when(mockSauce.getName()).thenReturn(ingredientName);
        when(mockSauce.getType()).thenReturn(IngredientType.FILLING);

        // Устанавливаем булочки и добавляем ингредиент
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);

        // Получаем чек
        String receipt = burger.getReceipt();

        // Проверяем наличие названия ингредиента в чеке
        assertTrue(receipt.contains("= filling " + ingredientName + " ="));
    }

    // Проверка пустого бургера
    @Test
    void testEmptyBurger() {
        // Создаем пустой бургер
        Burger burger = new Burger();

        // Проверяем, что список ингредиентов пустой
        assertTrue(burger.ingredients.isEmpty(), "Список ингредиентов должен быть пустым при создании");

        // Проверяем размер списка
        assertEquals(0, burger.ingredients.size(), "Размер списка ингредиентов должен быть 0");

        // Проверяем поведение при работе с пустым списком
        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.removeIngredient(0);
        }, "Должен выбрасываться IndexOutOfBounds при удалении из пустого списка");

        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.moveIngredient(0, 1);
        }, "Должен выбрасываться IndexOutOfBounds при перемещении в пустом списке");

    }

    // Проверка цены булочек
    @ParameterizedTest
    @ValueSource(doubles = {0.0, 50.0, 100.0})
    void testBunPrice(double price) {
        // Настраиваем цену булочки
        when(mockBun.getPrice()).thenReturn((float) price);
        burger.setBuns(mockBun);

        // Проверяем расчет цены
        assertEquals(price * 2, burger.getPrice(), 0.0, "Расчет цены булочек должен быть корректным");
    }

    @AfterEach
    // Сброс моков после каждого теста
    void tearDown() {
        reset(mockBun, mockSauce, mockFilling);
    }
}