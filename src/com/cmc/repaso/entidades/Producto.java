package com.cmc.repaso.entidades;

public class Producto {

	public String nombre;
	public double precio;

	public Producto(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
	}

	public void setPrecio(double precio) {

		if (precio < 0) {
			this.precio = precio * -1;
		} else {
			this.precio = precio;
		}
	}

	public double calcularPrecioPromo(double descuento) {

		double valorDescuento;
		double precioFinal;

		valorDescuento = precio * descuento / 100;
		precioFinal = precio - valorDescuento;

		return precioFinal;
	}
}