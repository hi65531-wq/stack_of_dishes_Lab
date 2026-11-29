package org.example;

public class DishStack {
    
    private Dish[] dishes;
    private int top;

    public DishStack() {
        dishes = new Dish[10];
        top = -1;
    }

    public void push(Dish dish) {
        if (top == dishes.length - 1) {
            System.out.println("Stack is full.");
        }
        else {
            top++;
            dishes[top] = dish;
        }
    }

    public Dish pop() {
        if (top == - 1) {
            return null;
        }

        Dish removedDish = dishes[top];
        dishes[top] = null;
        top--;
        return removedDish;
    }

    public Dish peek() {
        if (top == - 1) {
            return null;
        }
        return dishes[top];
    }

    public int size() {
        return top + 1;
    }
}
