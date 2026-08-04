package com.cmc.repaso.entidades;

public class Validacion {
	
public boolean validarMonto(double monto) {
		
		boolean resultado;
		
		if (monto > 0) {
			resultado = true;
		} else {
			resultado = false;
		}
		
		return resultado;
	}

}
