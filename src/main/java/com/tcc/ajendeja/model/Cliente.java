package com.tcc.ajendeja.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data

@Entity
@Table(name = "Cliente")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cliente")
	private Integer id;
	
	@NotBlank(message = "O nome é obrigatorio!")
	@Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres!")
	@Column(name = "nome", length = 200, nullable = false)
	private String nome;
	
	@NotBlank(message = "O telefone é obrigatorio!")
	@Column(name = "telefone", length = 15, nullable = false)
	private String telefone;
	
	
	//@Email(massage = "Insira um email válido!")  ser para verificar o gmail
	@NotBlank(message = "O gmail é obrigatorio!")
	@Column(name = "gmail", length = 50, nullable = false)
	private String gmail;
	
	@NotBlank(message = "A senha é obrigatorio!")
	@Column(name = "senha", columnDefinition = "TEXT", nullable = false)
	private String senha;
	

}
