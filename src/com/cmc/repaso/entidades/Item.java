package com.cmc.repaso.entidades;

public class Item {
	
	public String nombre;
	public int productosActuales;
	public int productosDevueltos;
	public int productosVendidos;

	public void imprimir() {

		System.out.println("Nombre: " + nombre);
		System.out.println("Productos actuales: " + productosActuales);
		System.out.println("Productos vendidos: " + productosVendidos);
		System.out.println("Productos devueltos: " + productosDevueltos);
	}

	public void vender(int cantidad) {

		productosActuales = productosActuales - cantidad;
		productosVendidos = productosVendidos + cantidad;
	}

	public void devolver(int cantidad) {

		productosActuales = productosActuales + cantidad;
		productosVendidos = productosVendidos - cantidad;
		productosDevueltos = productosDevueltos + cantidad;
	}

}
