package org.cuatrovientos;

public class Taquilla implements Runnable {
    
    private String nombre;
    private ColaCine cola;

    public Taquilla(String nombre, ColaCine cola) {
        this.nombre = nombre;
        this.cola = cola;
    }

    @Override
	public void run() {

    }
}
