package org.cuatrovientos;

import java.util.Random;

public class Taquilla implements Runnable {
    
    private String nombre;
    private ColaCine cola;
    private boolean abierto;

    public Taquilla(String nombre, ColaCine cola) {
        this.nombre = nombre;
        this.cola = cola;
        this.abierto = true;
    }

    @Override
	public void run() {
        while (this.abierto) {
            String cliente;
            try {
                cliente = this.colaCine.getCliente();
            } catch (InterruptedException e) {
                System.out.println("No se ha podido coger el cliente!");
            }

            if (cliente != "") {
                Random rnd = new Random();
                try {
                    int tiempoEspera = rnd.nextInt(ConfiguracionCine.MIN_TIEMPO_ENTRADA, ConfiguracionCine.MAX_TIEMPO_ENTRADA);
                    Thread.sleep(tiempoEspera);
                } catch (InterruptedException e) {
                    System.out.println("No se ha podido vender la entrada!");
                }
                System.out.println("Se le ha vendido una entrada a " + cliente);
            } else {
                System.out.println("No hay clientes en la cola")
            }
        }

        System.out.println("Se ha cerrado la cola!")
    }

    public void cerrar() {
        this.abierto = false;
        while (this.isAlive()) {}
    }
}
