package org.cuatrovientos;

import java.util.ArrayList;
import java.util.List;

public class ColaCine {
    private List<String> clientes = new ArrayList<String>();
    private int maxEntradas;
    private int vendidas;
    
    public ColaCine(int asientos) {
        this.maxEntradas = asientos;
        this.vendidas = 0;
    }

    public synchronized void setCliente(String cliente) {
        clientes.add(cliente);
        notifyAll();
    }

    public synchronized String getCliente() throws InterruptedException {
        if (vendidas > maxEntradas) {
            return null;
        }

        while (clientes.size() == 0) {
            wait();
        }

        String cliente = clientes.get(0);

        clientes.remove(0);
        vendidas++;

        return cliente;
    }

    public int getCantidadClientes() {
        return clientes.size();
    }

    public int getVendidas() {
        return vendidas;
    }    
}
