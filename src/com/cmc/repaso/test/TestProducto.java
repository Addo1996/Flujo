package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Producto;

public class TestProducto {

	public static void main(String[] args) {
		
		Producto producto1 = new Producto("Televisor", 500);

		System.out.println("Nombre: " + producto1.nombre);
		System.out.println("Precio inicial: " + producto1.precio);

		producto1.setPrecio(-600);

		System.out.println("Precio corregido: " + producto1.precio);

		double precioPromocion;

		precioPromocion = producto1.calcularPrecioPromo(10);

		System.out.println("Precio con descuento: " + precioPromocion);

	}

}
