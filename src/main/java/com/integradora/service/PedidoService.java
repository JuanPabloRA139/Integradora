package com.integradora.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.integradora.datastructures.ArrayQueue;
import com.integradora.datastructures.ArrayStack;
import com.integradora.datastructures.Node;
import com.integradora.datastructures.SinglyLinkedList;
import com.integradora.model.HistorialPedido;
import com.integradora.model.Pedido;
import com.integradora.model.dto.PedidoRequest;
import com.integradora.model.dto.PedidoResponse;

@Service
public class PedidoService {
    SinglyLinkedList listaPedidos = new SinglyLinkedList(); 
    ArrayQueue<Pedido> atenderPedidos = new ArrayQueue<>(); 
    ArrayStack historial = new ArrayStack<>(); 

    public SinglyLinkedList getListaPedidos() {
        return listaPedidos;
    }

    public void setListaPedidos(SinglyLinkedList listaPedidos) {
        this.listaPedidos = listaPedidos;
    }

    public ArrayQueue getAtenderPedidos() {
        return atenderPedidos;
    }

    public void setAtenderPedidos(ArrayQueue atenderPedidos) {
        this.atenderPedidos = atenderPedidos;
    }

    public ArrayStack getHistorial() {
        return historial;
    }

    public void setHistorial(ArrayStack historial) {
        this.historial = historial;
    }

    public PedidoResponse registrarPedido(PedidoRequest request){
        if(request.getNombreCliente() == null || request.getNombreCliente().isBlank()){
            throw new IllegalArgumentException("El nombre no puede ir vacío");
        }
        if(request.getDescripcion() == null || request.getDescripcion().isBlank()){
            throw new IllegalArgumentException("La descripción no puede ir vacío");
        }
        if(request.getMonto() <= 0){
            throw new IllegalArgumentException("El monto no puede ir vacío");
        }
        int nuevoId = listaPedidos.size() + 1;
        Pedido pedido = new Pedido(nuevoId, 
            request.getNombreCliente(),
             request.getDescripcion(), 
             request.getMonto(),
             "REGISTRADO"
            );
        listaPedidos.addLast(pedido);
        atenderPedidos.enqueue(pedido);
        historial.push(new HistorialPedido("CREAR", null, pedido)); 
        return new PedidoResponse(pedido.getId(), pedido.getNombreCliente(), pedido.getDescripcion(), pedido.getMonto(), pedido.getEstado());
    }

    public List<Pedido> listarPedidos(){
        ArrayList lista = new ArrayList<>();
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            lista.add(p);
            actual = actual.next;
        }
        return lista;
    }

    public Pedido buscarPorId(int id) {
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            if(p.getId() == id){
                return p;
            }
            actual = actual.next;
        }
        return null;
    } 

    public Pedido cancelarPedido(int id) {
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            if(p.getId() == id){
                int n = atenderPedidos.size();
                Pedido pedidoAntes = new Pedido(p.getId(), p.getNombreCliente(), p.getDescripcion(), p.getMonto(), p.getEstado());
                p.setEstado("CANCELADO");
                Pedido pedidoDespues = new Pedido(p.getId(), p.getNombreCliente(), p.getDescripcion(), p.getMonto(), p.getEstado());
                for(int i = 0; i < n; i++){
                    Pedido temporal = atenderPedidos.poll();
                    if(temporal.getId() != id){
                        atenderPedidos.enqueue(temporal);
                    }
                }
                historial.push(new HistorialPedido("CANCELAR", pedidoAntes, pedidoDespues));
                return p;
            }
            actual = actual.next;
        }
        return null;
    }

    public double sumaTotal(Node actual) {
    if (actual == null) {
        return 0;
    }
    Pedido p = (Pedido) actual.data;
    return p.getMonto() + sumaTotal(actual.next);
    }

public Pedido despachar() {
    int n = atenderPedidos.size();
    Pedido sig = null;
    for (int i = 0; i < n; i++) {
        Pedido p = atenderPedidos.poll();
        if (p.getEstado().equals("REGISTRADO") || p.getEstado().equals("EN_PREPARACION")) {
            sig = p;
            break;
        } else {
            atenderPedidos.enqueue(p);
        }
    }
     if (sig == null) {
        return null; 
    }
     Pedido pedidoAntes = new Pedido(sig.getId(), sig.getNombreCliente(), sig.getDescripcion(), sig.getMonto(), sig.getEstado());
     sig.setEstado("DESPACHADO");
     Pedido pedidoDespues = new Pedido(sig.getId(), sig.getNombreCliente(), sig.getDescripcion(), sig.getMonto(), sig.getEstado());
     Node actual = listaPedidos.getHead();
     while(actual != null){
        Pedido p = (Pedido) actual.data;
        if(p.getId() == sig.getId()){
            p.setEstado("DESPACHADO");
            break;
        }
        actual = actual.next;
    }

    historial.push(new HistorialPedido("DESPACHAR", pedidoAntes, pedidoDespues));
    return sig;
    }


    public int totalPedidos(){
        return listaPedidos.size();
    }

    public double totalMonto(){
        return sumaTotal(listaPedidos.getHead());
    }

    public int totalRegistrados(){
        int total = 0;
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            if(p.getEstado().equals("REGISTRADO")){
              total++;
            }
            actual = actual.next;
        }
        return total;
    }

    public int totalCancelados(){

        int total = 0;
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            if(p.getEstado().equals("CANCELADO")){
              total++;
            }
            actual = actual.next;
        }
        return total;
    }

    public int totalDespachado(){
        int total = 0;
        Node actual = listaPedidos.getHead();
        while(actual != null){
            Pedido p = (Pedido) actual.data;
            if(p.getEstado().equals("DESPACHADO")){
              total++;
            }
            actual = actual.next;
        }
        return total;
    }

    public String estadisticas(){
        return "Total de pedidos:"+totalPedidos()+"\nTotal monto: "+totalMonto()+"\nTotal registrados: "+totalRegistrados()+ "\nTotal despachados: "+totalDespachado()+"\nTotal cancelados: "+totalCancelados();
    }

    public Pedido rollback() {
      if (historial.isEmpty()) {
          System.out.println("No hay operaciones para hacer rollback");
          return null;
      }

      HistorialPedido ultimo = (HistorialPedido) historial.pop();
      Pedido antes = ultimo.getPedidoAntes();
      Pedido despues = ultimo.getPedidoDespues();

      if (ultimo.getTipoOperacion().equals("CREAR")) {
          listaPedidos.remove(despues); 
        int n = atenderPedidos.size();
        for (int i = 0; i < n; i++) {
            Pedido p = atenderPedidos.poll();
            if (p.getId() != despues.getId()) {
                atenderPedidos.enqueue(p);
            }
        }
        return null; 
    }
      if (ultimo.getTipoOperacion().equals("DESPACHAR")) {
        Node actual = listaPedidos.getHead();
        while (actual != null) {
            Pedido p = (Pedido) actual.data;
            if (p.getId() == antes.getId()) {
                p.setEstado("REGISTRADO");
                break;
            }
            actual = actual.next;
        }
        atenderPedidos.enqueue(antes);
        return antes;
    }
      if (ultimo.getTipoOperacion().equals("CANCELAR")) {
        if (antes == null) return null; 

        Node actual = listaPedidos.getHead();
        while (actual != null) {
            Pedido p = (Pedido) actual.data;
            if (p.getId() == antes.getId()) {
                p.setEstado("REGISTRADO"); 
                break;
            }
            actual = actual.next;
         }
          atenderPedidos.enqueue(antes);
          return antes;
      }
       return null;
   }
} 
 