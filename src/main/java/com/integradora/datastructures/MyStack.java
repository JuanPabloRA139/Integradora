package com.integradora.datastructures;

public interface MyStack<T> {

    public void push(T value);
    T pop();
    T peek();
    boolean isEmpty();
    int size();
    void clear();
    void println();
    
}
