package homework;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParallelDemoTest {

    @Test
    void slowTest1() throws InterruptedException {
        Thread.sleep(1000); // имитация долгого теста
        System.out.println("🟢 SlowTest1 завершился в потоке: " + Thread.currentThread().getName());
        assertEquals(1, 1);
    }

    @Test
    void slowTest2() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("🔵 SlowTest2 завершился в потоке: " + Thread.currentThread().getName());
        assertEquals(2, 2);
    }

    @Test
    void slowTest3() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("🟣 SlowTest3 завершился в потоке: " + Thread.currentThread().getName());
        assertEquals(3, 3);
    }
}