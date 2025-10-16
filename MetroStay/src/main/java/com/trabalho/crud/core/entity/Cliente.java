package com.trabalho.crud.core.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"Cliente\"")
public class Cliente {

	@Id
	
	private String CPF;

	private String name;

	private String email;
	
	private String telefone;

	public Cliente() {
	}

	public Cliente(String CPF, String name, String email, String telefone) {
		this.CPF = CPF;
		this.name = name;
		this.email = email;
		this.telefone = telefone;
	}

	private Cliente(Builder builder) {
		this.CPF = builder.CPF;
		this.name = builder.name;
		this.email = builder.email;
		this.telefone = builder.telefone;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String CPF) {
		this.CPF = CPF;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {

		private String CPF;

		private String name;

		private String email;

		public Builder CPF(String CPF) {
			this.CPF = CPF;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder email(String email) {
			this.email = email;
			return this;
		}

		public Builder telefone(String telefone) {
			this.telefone = telefone;
			return this;
		}

		public Cliente build() {
			return new Cliente(this);
		}

	}

}
