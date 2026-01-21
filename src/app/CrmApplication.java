package app;

import console.*;
import service.ClientService;
import service.OrderService;

public class CrmApplication {

    public static void main(String[] args) {
        ClientService clientService = new ClientService();
        OrderService orderService = new OrderService();

        CommandDispatcher dispatcher = new CommandDispatcher();

        dispatcher.register(new AddClientCommand(clientService));
        dispatcher.register(new PrintAllClientsCommand(clientService));
        dispatcher.register(new FindClientsByNameCommand(clientService));
        dispatcher.register(new FindClientByIdCommand(clientService));
        dispatcher.register(new CreateOrderCommand(orderService));
        dispatcher.register(new ShowClientOrdersCommand(orderService));
        dispatcher.register(new HelpCommand()); //Сюда передается реализация Command - AddClientCommand
        

        ConsoleRunner runner = new ConsoleRunner(dispatcher);
        runner.run();
    }
}
