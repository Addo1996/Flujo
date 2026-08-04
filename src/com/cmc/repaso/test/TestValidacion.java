package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Validacion;

public class TestValidacion {

	public static void main(String[] args) {
		
		Validacion v1 = new Validacion();

		boolean resultado1 = v1.validarMonto(100);
		boolean resultado2 = v1.validarMonto(-39);
		boolean resultado3 = v1.validarMonto(0);

		System.out.println("¿El monto 100 es válido?: " + resultado1);
		System.out.println("¿El monto -39 es válido?: " + resultado2);
		System.out.println("¿El monto 0 es válido?: " + resultado3);

	}

}
