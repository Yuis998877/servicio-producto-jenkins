package com.producto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUCTO")
public class Producto {
	
	@Id
	@Column(name = "ID")
	@GeneratedValue
	private Integer id;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "PRECIO")
	private double prevcio;

	public Producto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Producto(Integer id, String nombre, double prevcio) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.prevcio = prevcio;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrevcio() {
		return prevcio;
	}

	public void setPrevcio(double prevcio) {
		this.prevcio = prevcio;
	}

}
