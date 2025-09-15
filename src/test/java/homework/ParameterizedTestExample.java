package homework;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ParameterizedTestExample {

    // Метод-поставщик данных (возвращает поток целых чисел)
    static Stream<Integer> evenNumbers() {
        return Stream.of(2, 4, 6, 8, 10);
    }

    @ParameterizedTest(name = "Проверяем число {0} на чётность")
    @MethodSource("evenNumbers")
    void testEvenNumber(int number) {
        assertTrue(number % 2 == 0, number + " должно быть чётным");
    }
}