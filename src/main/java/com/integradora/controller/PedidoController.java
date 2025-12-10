package com.integradora.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.integradora.model.Pedido;
import com.integradora.model.dto.PedidoRequest;
import com.integradora.model.dto.PedidoResponse;
import com.integradora.service.PedidoService;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> registrarPedido(@RequestBody PedidoRequest request){
        System.out.println("Pedido creado para: "+request.getNombreCliente());
        try {
            PedidoResponse response = pedidoService.registrarPedido(request);
            System.out.println("Pedido #" + response.getId() + " registrado");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos(){
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> consultarId(@PathVariable int id){
        Pedido p = pedidoService.buscarPorId(id);

        if(p == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pedidoService.buscarPorId(id));   
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Pedido> borrarPedido(@PathVariable int id) {
    Pedido p = pedidoService.cancelarPedido(id);
    if (p == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(p);
}
    @PostMapping("/despachar")
    public ResponseEntity<?> despacharPedido(){
        Pedido p = pedidoService.despachar();
        if(p == null){
            return ResponseEntity.status(409).body("No hay pedidos por despachar");
        }
        return ResponseEntity.ok(p);
    }
    @GetMapping("/estadisticas")
    public ResponseEntity<?> estadisticasPedidos(){
        return ResponseEntity.ok(pedidoService.estadisticas());
    }
    
    @GetMapping("/total-recursivo")
    public ResponseEntity<?> calcularTotal(){
        double monto = pedidoService.sumaTotal(pedidoService.getListaPedidos().getHead());
        return ResponseEntity.ok("El monto total es de:"+monto);
    }
    @PostMapping("/rollback")
    public ResponseEntity<?> rollBack() {
      Pedido pedido = pedidoService.rollback();
      if (pedido != null) {
        return ResponseEntity.ok(pedido);
      } else {
        return ResponseEntity.ok("Rollback realizado correctamente");
      }
    }
}
