package com.tcc.ajendeja.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tcc.ajendeja.dto.ClienteDto;
import com.tcc.ajendeja.model.Cliente;
import com.tcc.ajendeja.security.Token;
import com.tcc.ajendeja.service.ClienteService;

import jakarta.validation.Valid;


@RestController
@CrossOrigin("*")
@RequestMapping("/cliente")
public class ClienteController{
	
	
	private ClienteService clienteService;
	
	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@GetMapping
	public ResponseEntity<List<Cliente>>listaCliente() {
		return ResponseEntity.status(200).body(clienteService.listarCliente());
	}
	
	@PostMapping
	public ResponseEntity<Cliente> criarCliente(@Valid @RequestBody Cliente cliente) {
		return ResponseEntity.status(201).body(clienteService.criarCliente(cliente));
	}
	
	@PutMapping
	public ResponseEntity<Cliente> editarCliente(@Valid @RequestBody Cliente cliente) {
		return ResponseEntity.status(200).body(clienteService.editarCliente(cliente));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> excluirCliente (@PathVariable Integer id) {
		clienteService.excluirCliente(id);
		return ResponseEntity.status(204).build();
	}
	
	@PostMapping("/login")
	public ResponseEntity<Token> logar(@Valid @RequestBody ClienteDto cliente) {
		Token token = clienteService.gerarToken(cliente);
		if (token != null) {
			return ResponseEntity.ok(token);
		}
		return ResponseEntity.status(403).build();
	}
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> handleValidationException(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<>();
		
		ex.getBindingResult().getAllErrors().forEach((error) -> {
			String fieldName = ((FieldError) error).getField();
			String errorMessage = error.getDefaultMessage();
			errors.put(fieldName, errorMessage);
		});
		
		return errors;
	}

}
