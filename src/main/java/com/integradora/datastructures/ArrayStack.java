package com.integradora.datastructures;

import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {

    private Object[] data;
    private int top;

    public ArrayStack() {
        this(10);
    }

    public ArrayStack(int initialCapacity) {
        this.data = new Object[initialCapacity];
        this.top = 0;
    }

    @Override
    public void push(T value) {
        ensureCapacity();
        data[top++] = value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            System.out.println("No se encuentran elementos en el stack");
            return null;
        }
        T value = (T) data[--top];
        data[top] = null;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            System.out.println("La pila está vacía, no puedes obtener ningún elemento");
            return null;
        }
        return (T) data[top - 1];
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }

    @Override
    public void clear() {
        Arrays.fill(data, 0, top, null);
        top = 0;
    }

    private void ensureCapacity() {
        if (top == data.length) {
            int newCapacity = data.length * 2;
            data = Arrays.copyOf(data, newCapacity);
        }
    }

    @Override
    public void println() {
        if (isEmpty()) {
            System.out.println("Stack vacío");
            return;
        }

        System.out.print("Stack (bottom → top): ");
        for (int i = 0; i < top; i++) {
            System.out.print(data[i]);
            if (i < top - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < top; i++) {
            sb.append(data[i]);
            if (i < top - 1) sb.append(" -> ");
        }
        sb.append("]");
        return sb.toString();
    }
}