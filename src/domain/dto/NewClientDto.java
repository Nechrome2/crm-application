package domain.dto;

import domain.Client;

public class NewClientDto {
    private final String name;
    private final String email;

    public NewClientDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public Client toEntity(int id) {
        Client newClient = new Client();
        newClient.id = id;
        newClient.name = this.name;
        newClient.email = this.email;
        return newClient;
    }
}
