package org.cuatrovientos;

import java.util.Random;

public class Taquilla implements Runnable {
    
    private String nombre;
    private ColaCine cola;
    private boolean abierto;
    private int entradasVendidas;
    private Random rnd = new Random();
    public Taquilla(String nombre, ColaCine cola) {
        this.nombre = nombre;
        this.cola = cola;
        this.abierto = true;
        this.entradasVendidas = 0;
    }

    @Override
	public void run() {
        while (abierto) {
            String cliente = null;
            try {
                cliente = cola.getCliente();
            } catch (InterruptedException e) {
                System.out.println("No se ha podido coger el cliente!");
            }

            if (cliente == null) {
                System.out.println("No hay clientes en la cola");
                break;
            }
            
            try {
                int tiempoEspera = rnd.nextInt(ConfiguracionCine.MIN_TIEMPO_ENTRADA, ConfiguracionCine.MAX_TIEMPO_ENTRADA);
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                System.out.println("No se ha podido vender la entrada!");
            }
            
            System.out.println("Se le ha vendido una entrada a " + cliente);
            entradasVendidas++;
        }

        System.out.println("Se ha cerrado la cola!");
    }

    public void cerrar() {
        abierto = false;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }
}
