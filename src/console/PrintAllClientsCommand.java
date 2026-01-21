package console;

import service.ClientService;

public class PrintAllClientsCommand implements Command {

    private final ClientService clientService;

    public PrintAllClientsCommand(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String name() {
        return "print-all-clients";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 1) {
            System.out.println("Использование: print-all-clients");
            return;
        }

        System.out.println("Список всех клиентов:");
        clientService.printAllClients();

        if (clientService.findClientsByName("").isEmpty()) {
            System.out.println("Клиентов нет.");
        }
    }
}