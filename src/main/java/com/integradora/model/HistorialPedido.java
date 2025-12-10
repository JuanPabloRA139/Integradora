package com.integradora.model;

public class HistorialPedido {
    private String tipoOperacion; 
    private Pedido pedidoAntes;
    private Pedido pedidoDespues;

    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public Pedido getPedidoAntes() {
        return pedidoAntes;
    }

    public void setPedidoAntes(Pedido pedidoAntes) {
        this.pedidoAntes = pedidoAntes;
    }

    public Pedido getPedidoDespues() {
        return pedidoDespues;
    }

    public void setPedidoDespues(Pedido pedidoDespues) {
        this.pedidoDespues = pedidoDespues;
    }

    public HistorialPedido(String tipoOperacion, Pedido pedidoAntes, Pedido pedidoDespues){
        this.tipoOperacion = tipoOperacion;
        this.pedidoAntes = pedidoAntes;
        this.pedidoDespues = pedidoDespues;
    }
}
