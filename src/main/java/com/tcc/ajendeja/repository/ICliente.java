package com.tcc.ajendeja.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcc.ajendeja.model.Cliente;

public interface ICliente extends JpaRepository<Cliente, Integer>{

	public Cliente findBynomeOrGmail(String nome, String gmail);

}
