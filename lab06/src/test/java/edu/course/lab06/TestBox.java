package edu.course.lab06;

import edu.course.lab06.home.Box;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestBox {

    @Test
    void testStringBox() {
        Box<String> box = new Box<>("Initial");
        assertEquals("Initial", box.get());

        box.set("Updated");
        assertEquals("Updated", box.get());

        // ошибка типа:
        // box.set(123);
    }

    @Test
    void testIntegerBox() {
        Box<Integer> box = new Box<>(42);
        assertEquals(42, box.get());

        box.set(100);
        assertEquals(100, box.get());
    }
}
