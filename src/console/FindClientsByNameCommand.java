package console;

import service.ClientService;
import domain.Client;
import java.util.List;

public class FindClientsByNameCommand implements Command {

    private final ClientService clientService;

    public FindClientsByNameCommand(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String name() {
        return "find-clients-by-name";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 2) {
            System.out.println("Использование: find-clients-by-name <имя>");
            return;
        }

        String searchName = args[1];

        List<Client> foundClients = clientService.findClientsByName(searchName);

        if (foundClients.isEmpty()) {
            System.out.println("Клиенты с именем '" + searchName + "' не найдены.");
        } else {
            System.out.println("Найденные клиенты:");
            for (Client client : foundClients) {
                System.out.println("ID: " + client.id + ", Имя: " + client.name + ", Email: " + client.email);
            }
        }
    }
}