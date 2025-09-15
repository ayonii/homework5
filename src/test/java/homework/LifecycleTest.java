package homework;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class LifecycleTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 BeforeAll: запущен один раз перед всеми тестами");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("▶ BeforeEach: запущен перед каждым тестом");
    }

    @Test
    void testEquals() {
        assertEquals(4, 4, "4 должно быть равно 4");
    }

    @Test
    void testTrue() {
        assertTrue(2 % 2 == 0, "2 делится на 2 без остатка");
    }

    @Test
    void testFalse() {
        assertFalse(5 % 2 == 0, "5 не делится на 2 без остатка");
    }

    @AfterEach
    void afterEach() {
        System.out.println("◀ AfterEach: запущен после каждого теста");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("🏁 AfterAll: запущен один раз после всех тестов");
    }
}