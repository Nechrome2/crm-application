package repository;

import domain.Client;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import domain.Order;

public class ClientRepository {
    
    private Map<Integer, Client> clients = new HashMap<>();
    private int currentId = 1;

    private Map<Integer, Order> orders = new HashMap<>();
    private int currentOrderId = 1;

    public void save(Client client) {
        client.id = currentId;   // настоящий id клиента тут
        clients.put(client.id, client);
        currentId++;
    }

    public void saveOrder(Order order) {
        order.id = currentOrderId;
        orders.put(order.id, order);
        currentOrderId++;
    }
    
    public List<Order> findOrdersByClientId(int clientId) {
        List<Order> result = new ArrayList<>();
        for (Order order: orders.values()) {
            if (clientId == order.clientId) {
                result.add(order);
            }
        }
        return result;
    }

    public void printAllClients() {
        for(Client client : clients.values()) {
            System.out.println(client.id + " " + client.name + " " + client.email);
        }
    }

    public Client findClientById(int id) {
        return clients.get(id);
    }

    public List<Client> findClientsByName(String name) {
        List<Client> result = new ArrayList<>();
        for (Client client : clients.values()) {
            if (client.name.toLowerCase().contains(name.toLowerCase())) {
                result.add(client);
            }
        }
        return result;
    }
}
