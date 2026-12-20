package org.cuatrovientos;

import java.util.Random;

public class GeneradorClientes implements Runnable {

    private boolean abierto;
    private ColaCine cola;

    public GeneradorClientes(ColaCine cola) {
        this.cola = cola;
        this.abierto = true;
    }

    private Random random = new Random();

    private int numClientes = 0;

    @Override
	public void run() {

        while (this.abierto) {
            String nuevoCliente = "Cliente nº" + numClientes;
            cola.setCliente(nuevoCliente);

            int tiempoEspera = random.nextInt(ConfiguracionCine.MIN_CLIENTES, ConfiguracionCine.MAX_CLIENTES);
            try {
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                System.out.println("No se pueden generar más clientes!");
                break;
            }
        }
        
	}

}
