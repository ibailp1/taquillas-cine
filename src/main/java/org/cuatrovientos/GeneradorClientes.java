package org.cuatrovientos;

import java.util.Random;

public class GeneradorClientes implements Runnable {

    private boolean abierto;
    private ColaCine cola;
    private int contadorClientes;

    public GeneradorClientes(ColaCine cola) {
        this.cola = cola;
        this.abierto = true;
        this.contadorClientes = 0;
    }

    private Random random = new Random();

    @Override
	public void run() {

        while (abierto) {
            String nuevoCliente = "Cliente nº" + contadorClientes;
            cola.setCliente(nuevoCliente);
            contadorClientes++;

            int clientesPorMinuto = random.nextInt(ConfiguracionCine.MIN_CLIENTES, ConfiguracionCine.MAX_CLIENTES + 1);

            int tiempoEspera = ConfiguracionCine.MINUTO_REAL / clientesPorMinuto;
            try {
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                System.out.println("No se pueden generar más clientes!");
                break;
            }
        }
        
	}

    public int getContadorClientes() {
        return contadorClientes;
    }

}
