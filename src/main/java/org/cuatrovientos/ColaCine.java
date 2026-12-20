package org.cuatrovientos;

import java.util.ArrayList;
import java.util.List;

public class ColaCine {
    private List<String> clientes = new ArrayList<String>();
    private int maxEntradas;
    private int vendidas;
    
    public ColaCine(int asientos) {
        this.entradas = asientos;
    }

    public synchronized setCliente(String cliente) {
        clientes.add(cliente);
        notifyAll();
    }

    public synchronized String getCliente() {
        if (vendidas > maxEntradas) {
            return "";
        }

        while (this.clientes.size() == 0) {
            this.wait();
        }

        String cliente = clientes.get(0);

        clientes.remove(0);

        return cliente;
    }
}
