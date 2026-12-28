package org.cuatrovientos;

import java.util.ArrayList;
import java.util.List;

public class ColaCine {
    private List<String> clientes = new ArrayList<String>();
    private int maxEntradas;
    private int vendidas;
    private boolean cerrada;
    
    public ColaCine(int asientos) {
        this.maxEntradas = asientos;
        this.vendidas = 0;
        this.cerrada = false;
    }

    public synchronized void setCliente(String cliente) {
        clientes.add(cliente);
        notifyAll();
    }

    public synchronized String getCliente() throws InterruptedException {
        while (clientes.size() == 0 && !cerrada && vendidas < maxEntradas) {
            wait();
        }

        if (vendidas >= maxEntradas || clientes.size() == 0) {
            return null;
        }

        String cliente = clientes.get(0);

        clientes.remove(0);
        vendidas++;

        return cliente;
    }

    public synchronized void cerrar() {
        cerrada = true;
        notifyAll();
    }

    public int getCantidadClientes() {
        return clientes.size();
    }

    public int getVendidas() {
        return vendidas;
    }    
}
