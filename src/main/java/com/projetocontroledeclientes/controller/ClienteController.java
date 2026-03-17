package com.projetocontroledeclientes.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetocontroledeclientes.entity.Cliente;
import com.projetocontroledeclientes.service.ClienteService;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
	
	private final ClienteService clienteService;
	
	public ClienteController (ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@PostMapping("/")
	public ResponseEntity <Cliente> salvarCliente (@RequestBody Cliente cliente) {
		Cliente salvarCliente = clienteService.salvarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvarCliente);
	}
	
	@GetMapping
	public ResponseEntity <List<Cliente>> buscarTodosClientes() {
		List <Cliente> cliente = clienteService.buscarTodosClientes();
		return ResponseEntity.ok(cliente);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity <Cliente> buscarClientePorId(@PathVariable Long id) {
		Cliente cliente = clienteService.buscarClientePorId(id);
		if(cliente != null) {
			return ResponseEntity.ok(cliente);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity <Cliente> atualizarCliente (@PathVariable Long id, @RequestBody Cliente cliente) {
		Cliente atualizarCliente = clienteService.atualizarCliente(id, cliente);
		if(atualizarCliente != null) {
			return ResponseEntity.ok(atualizarCliente);
		}
		else {
			return ResponseEntity.noContent().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity <Void> apagarCliente (@PathVariable Long id) {
		boolean apagado = clienteService.deletarCliente(id);
		if(apagado) {
			return ResponseEntity.noContent().build();
		}
		else {
			return ResponseEntity.notFound().build();		}
	}
}
