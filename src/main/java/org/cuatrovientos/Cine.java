package org.cuatrovientos;

public class Cine 
{
    public static void main(String[] args)
    {
		ColaCine cola = new ColaCine(ConfiguracionCine.ASIENTOS_CINE);
		
		Taquilla taquilla1 = new Taquilla("Taquilla 1", cola);
		Thread hiloCola1 = new Thread(taquilla1);

        Taquilla taquilla2 = new Taquilla("Taquilla 2", cola);
		Thread hiloCola2 = new Thread(taquilla2);
		
		GeneradorClientes generadorClientes = new GeneradorClientes(cola);
		Thread hiloGeneradorClientes = new Thread(generadorClientes);
		
    }
}
