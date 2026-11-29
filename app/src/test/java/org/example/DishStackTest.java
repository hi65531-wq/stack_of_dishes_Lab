package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DishStackTest {

    private DishStack stack;

    @BeforeEach
    public void setUp() {
        stack = new DishStack();
    }

    @Test
    public void testEmptyStack() {
        assertEquals(0, stack.size());
        assertNull(stack.peek());
        assertNull(stack.pop());
    }

    @Test
    public void testPush() {
        Dish dish = new Dish("Blue dish");

        stack.push(dish);

        assertEquals(1, stack.size());
        assertEquals(dish, stack.peek());
    }

    @Test
    public void testPop() {
        Dish first = new Dish("Red dish");
        Dish second = new Dish("Green dish");

        stack.push(first);
        stack.push(second);

        Dish removed = stack.pop();

        assertEquals(second, removed);
        assertEquals(1, stack.size());
        assertEquals(first, stack.peek());
    }

    @Test
    public void testPeek() {
        Dish dish = new Dish("Yellow dish");

        stack.push(dish);

        assertEquals(dish, stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    public void testStackFull() {
        for (int i = 0; i < 10; i++) {
            stack.push(new Dish("Dish " + i));
        }

        assertEquals(10, stack.size());

        Dish topDish = stack.peek();

        stack.push(new Dish("Extra dish"));

        assertEquals(10, stack.size());
        assertEquals(topDish, stack.peek());
    }

    @Test
    public void testSize() {
        stack.push(new Dish("Dish 1"));
        stack.push(new Dish("Dish 2"));
        stack.push(new Dish("Dish 3"));

        assertEquals(3, stack.size());

        stack.pop();

        assertEquals(2, stack.size());
    }
}