package com.integradora;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.integradora.model.Pedido;
import com.integradora.service.PedidoService;

@SpringBootApplication
public class FastfoodServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FastfoodServiceApplication.class, args);
	}

}
