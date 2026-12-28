package org.cuatrovientos;

import java.util.ArrayList;
import java.util.List;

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
		
		try {
            Thread.sleep(ConfiguracionCine.ABRIR_TAQUILLAS);
        } catch (InterruptedException e) {
            System.out.println("Se ha interrumpido la simulación");
        }

		for (Taquilla taquilla : taquillas) {
			taquilla.cerrar();
		}

		hiloGeneradorClientes.interrupt();

		try {
			hiloGeneradorClientes.join();
		} catch (InterruptedException e) {
			System.out.println("Error esperando al generador");
		}

		cola.cerrar();

		for (Thread hilo : hilosColas) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				System.out.println("Error esperando a las taquillas");
			}
		}

		System.out.println("Taquillas cerradas");


		System.out.println("Clientes generados: " + generadorClientes.getContadorClientes());
		System.out.println("Han entrado a ver la película: " + cola.getVendidas());
		System.out.println("Se han quedado sin entrada: " + cola.getCantidadClientes());
		System.out.println("Tiempo de simulación: " + (System.currentTimeMillis() - inicio) / 1000 + " segundos");
    }
}
