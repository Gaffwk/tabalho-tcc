package com.tcc.ajendeja.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteDto {
	private String nome;
	private String gmail;
	private String senha;
	
	
	public ClienteDto(String nome,  String gmail, String senha) {
		super();
		this.nome = nome;
		this.gmail = gmail;
		this.senha = senha;
	}
}
