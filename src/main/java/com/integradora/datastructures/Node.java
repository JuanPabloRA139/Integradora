package com.integradora.datastructures;

public class Node<T> {
    public T data;
    public Node<T> next;

    public Node(T data){
        this.data = data;
        this.next = null; //Opcional, pero no sesta mal para que no se olvide la referencia al instanciarlo es null
    }

}