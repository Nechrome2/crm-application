package service;

import repository.ClientRepository;
import domain.Client;
import domain.Order;
import java.util.List;

public class OrderService {
    private final ClientRepository repository;
    public OrderService () {
        this.repository = new ClientRepository();
    }    

    public void createOrder(int clientId, String description, double price) throws Exception{
        Client client = repository.findClientById(clientId);

        if(client == null) {
            throw new Exception("Клиент не найден");
        }

        Order order = new Order();
        order.clientId = clientId;
        order.description = description;
        order.price = price;
        
        repository.saveOrder(order);
        
    }

    public List<Order> findOrdersByClientId(int clientId) {
        return repository.findOrdersByClientId(clientId);
    }
}
