package service;

import repository.ClientRepository;
import domain.Client;
import domain.dto.NewClientDto;
import java.util.List;

public class ClientService {
    private final ClientRepository repository; // ссылка на инструмент работы с данными
    public ClientService() {
        this.repository = new ClientRepository();
    }



    public void create(NewClientDto dto) throws Exception {
        if (!dto.getEmail().contains("@")) {
            throw new Exception("В почте нет символа @");
        }

        Client client = dto.toEntity(0);// число 0 тут временно, в Репозитории свои значения

        repository.save(client);
    }

    public void printAllClients() {
        repository.printAllClients();
    }

    public Client findClientById(int id) {
        return repository.findClientById(id);
    }

    public List<Client> findClientsByName(String name) {
        return repository.findClientsByName(name);
    }

}
