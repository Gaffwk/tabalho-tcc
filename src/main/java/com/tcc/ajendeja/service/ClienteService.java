package com.tcc.ajendeja.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcc.ajendeja.dto.ClienteDto;
import com.tcc.ajendeja.model.Cliente;
import com.tcc.ajendeja.repository.ICliente;
import com.tcc.ajendeja.security.Token;
import com.tcc.ajendeja.security.TokenUtil;

import jakarta.validation.Valid;


@Service
public class ClienteService {
	
	private ICliente repository;
	private PasswordEncoder passwordEncoder;
	
	public ClienteService(ICliente repository) {
		this.repository = repository;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}
	
	public List<Cliente> listarCliente() {
		List<Cliente> lista = repository.findAll();
		return lista;
	}
	
	public Cliente criarCliente(Cliente cliente) {
		String encoder = this.passwordEncoder.encode(cliente.getSenha());
		cliente.setSenha(encoder);
		Cliente clienteNovo = repository.save(cliente);
		return clienteNovo;
	}
	
	public Cliente editarCliente(Cliente cliente) {
		String encoder = this.passwordEncoder.encode(cliente.getSenha());
		cliente.setSenha(encoder);
		Cliente clienteNovo = repository.save(cliente);
		return clienteNovo;
	}
	
	public Boolean excluirCliente(Integer id) {
		repository.deleteById(id);
		return true;
	}

	public Boolean validarSenha(Cliente cliente) {
		String senha = repository.getById(cliente.getId()).getSenha();
		Boolean valid = passwordEncoder.matches(cliente.getSenha(), senha);
		return valid;
	}

	public Token gerarToken(@Valid ClienteDto cliente) {
		Cliente client = repository.findBynomeOrGmail(cliente.getNome(), cliente.getGmail());
		if(client != null) {
			Boolean valid = passwordEncoder.matches(cliente.getSenha(), client.getSenha());
			if(valid) {
				return new Token(TokenUtil.createToken(client));
			}
		}
		return null;
	}
	
	


}
