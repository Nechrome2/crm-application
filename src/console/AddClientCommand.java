package console;

import service.ClientService;
import domain.dto.NewClientDto;

public class AddClientCommand implements Command{

    private final ClientService clientService;

    public AddClientCommand(ClientService clientService) {
        this.clientService = clientService;
    }

    public static AddClientCommand newAddClientCommand(ClientService cs) {
        return new AddClientCommand(cs);
    }
    @Override
    public String name() {
        return "add-client";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 3) {
            System.out.println("Форма ввода: add-client <name> <email>");
            return;
        }
        try {
            NewClientDto dto = new NewClientDto(args[1], args[2]);
            clientService.create(dto);
            System.out.println("Клиент добавлен");
        } catch (Exception e) {
            System.out.println("Возникла ошибка при добавлении клиента: " + e.getMessage());
        }

    }
}
