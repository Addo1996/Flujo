package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Item item1 = new Item();

		item1.nombre = "Camaras";
		item1.productosActuales = 20;

		System.out.println("----- Valores Iniciales -----");
		item1.imprimir();

		item1.vender(5);

		System.out.println("----- Después de vender -----");
		item1.imprimir();

		item1.devolver(2);

		System.out.println("----- Después de devolver -----");
		item1.imprimir();

		System.out.println();

		Item item2 = new Item();

		item2.nombre = "Mouse";
		item2.productosActuales = 20;

		System.out.println("----- Segundo Producto -----");
		item2.imprimir();

		item2.vender(8);
		item2.devolver(3);

		System.out.println("----- Estado Final -----");
		item2.imprimir();

	}

}
