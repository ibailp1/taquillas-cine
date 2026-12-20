package org.cuatrovientos;

import java.util.ArrayList;

import com.sun.tools.javac.util.List;

public class Cine 
{
    public static void main(String[] args)
    {

		long inicio = System.currentTimeMillis();

		ColaCine cola = new ColaCine(ConfiguracionCine.ASIENTOS_CINE);
		
		List<Taquilla> taquillas = new ArrayList<Taquilla>();
		List<Thread> hilosColas = new ArrayList<Thread>();

		for (int i = 0; i < ConfiguracionCine.CANTIDAD_TAQUILLAS; i++) {
			Taquilla taquilla = new Taquilla("Taquilla " + i, cola);
			taquillas.add(taquilla);

			Thread hiloCola = new Thread(taquilla);
			hilosColas.add(hiloCola);

			hiloCola.start();
		}
		
		GeneradorClientes generadorClientes = new GeneradorClientes(cola);
		Thread hiloGeneradorClientes = new Thread(generadorClientes);

		hiloGeneradorClientes.start();
		
		boolean peliculaEmpezada = false;
		while (!peliculaEmpezada) {
			if (System.currentTimeMillis() - inicio > ConfiguracionCine.ABRIR_TAQUILLAS) {
				peliculaEmpezada = true;
			}
		}

		for (Taquilla taquilla : taquillas) {
			taquilla.cerrar();
		}

		System.out.println("Taquillas cerradas");

		generadorClientes.interrupt();

    }
}
