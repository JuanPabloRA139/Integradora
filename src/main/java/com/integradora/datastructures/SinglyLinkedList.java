package com.integradora.datastructures;

import com.integradora.model.Pedido;

public class SinglyLinkedList<T> {
    private Node<T> head;
    private int size = 0;

    public Node<T> getHead() {
        return head;
    }
    public void setHead(Node<T> head) {
        this.head = head;
    }
    
    public void add(T data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }


        Node current = head; 
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }
    public boolean contiene(T data){
        Node current = head;
        while(current.next != null){
            if(current.data == data){
                return true;
            }
            current = current.next;
        }
        return false;
    }
    
    public void remove(T data) {
      if(head == null) return; 

      if(head.data.equals(data)){
        head = head.next;
        size--;
        return;
      }

      Node current = head;
        while(current.next != null){ 
          if(current.next.data.equals(data)){
             current.next = current.next.next;
               size--;
                 return;
          }
          current = current.next;
       }
   }
    public void addLast(T data){
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        size++;
    }
    public int size() {
        return size;
    }
    public void mostrarInfo(){
        Node current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Null");
    }
public int getId(int index) {
    if (index < 0 || index >= size) {
        throw new IndexOutOfBoundsException("Índice inválido: " + index);
    }
    Node current = head;

    for (int i = 0; i < index; i++) {
        current = current.next;
    }
    Pedido p = (Pedido) current.data;
    return p.getId(); 
}
}