package org.cuatrovientos;

public class Cine 
{
    public static void main(String[] args)
    {
		ColaCine cola = new ColaCine(ConfiguracionCine.ASIENTOS_CINE);
		
		for (int i = 0; i < ConfiguracionCine.CANTIDAD_TAQUILLAS; i++) {
			Taquilla taquilla = new Taquilla("Taquilla " + i, cola);
			Thread hiloCola = new Thread(taquilla);

			hiloCola.start();
		}
		
		GeneradorClientes generadorClientes = new GeneradorClientes(cola);
		Thread hiloGeneradorClientes = new Thread(generadorClientes);

		hiloGeneradorClientes.start();
		
    }
}
