package com.integradora.datastructures;

public interface IQueue<T> {

    T poll();
    void enqueue(T data);
    T peek();
    void println();
    boolean isEmpty();
    int size();
}