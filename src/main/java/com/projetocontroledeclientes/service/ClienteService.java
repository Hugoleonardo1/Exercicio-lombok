package com.projetocontroledeclientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetocontroledeclientes.entity.Cliente;
import com.projetocontroledeclientes.repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	public Cliente salvarCliente(Cliente cliente) {
		return clienteRepository.save(cliente);
	}

	public List<Cliente> buscarTodosClientes() {
		return clienteRepository.findAll();
	}

	public Cliente buscarClientePorId(Long id) {
		Optional<Cliente> clienteOptional = clienteRepository.findById(id);
		return clienteOptional.orElse(null);
	}

	public Cliente atualizarCliente(Long id, Cliente clienteAtualizado) {
		Optional<Cliente> clienteOptional = clienteRepository.findById(id);

		if (clienteOptional.isPresent()) {
			Cliente clienteBanco = clienteOptional.get();
			BeanUtils.copyProperties(clienteAtualizado, clienteBanco, "id");
			return clienteRepository.save(clienteBanco);
		}

		return null;
	}

	public boolean deletarCliente (Long id) {
		Optional <Cliente> clienteOptional = clienteRepository.findById(id);
		if(clienteOptional.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
		
	}

}
