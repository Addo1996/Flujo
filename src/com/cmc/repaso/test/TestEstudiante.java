package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {
		
		Estudiante estudiante1 = new Estudiante("Benito");

		estudiante1.Calificar(9);

		System.out.println("Nombre: " + estudiante1.nombre);
		System.out.println("Nota: " + estudiante1.nota);
		System.out.println("Resultado: " + estudiante1.resultado);

	}

}
