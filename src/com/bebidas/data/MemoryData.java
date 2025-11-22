package com.bebidas.data;

import com.bebidas.model.Client;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoryData {

    private static final List<Client> clients = new ArrayList<>();

    static {
        // alguns clientes de exemplo
        clients.add(new Client(1, "João da Silva", "joao@example.com", "(11) 99999-0001"));
        clients.add(new Client(2, "Maria Souza", "maria@example.com", "(11) 99999-0002"));
    }

    public static List<Client> getClients() {
        // devolve cópia para não estragar a lista interna
        return new ArrayList<>(clients);
    }

    public static void addClient(Client c) {
        // gera id simples
        int nextId = clients.size() + 1;
        c.setId(nextId);
        clients.add(c);
    }
}
