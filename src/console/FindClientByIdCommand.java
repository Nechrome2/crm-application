package console;

import service.ClientService;
import domain.Client;

public class FindClientByIdCommand implements Command {

    private final ClientService clientService;

    public FindClientByIdCommand(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String name() {
        return "find-client-by-id";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: find-client-by-id <id>");
            return;
        }

        try {
            int id = Integer.parseInt(args[1]);
            Client client = clientService.findClientById(id);

            if (client == null) {
                System.out.println("Клиент с ID " + id + " не найден.");
            } else {
                System.out.println("Найден клиент:");
                System.out.println("ID: " + client.id + ", Имя: " + client.name + ", Email: " + client.email);
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }
}