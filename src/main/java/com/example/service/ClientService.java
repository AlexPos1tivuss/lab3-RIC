
package com.example.service;

import com.example.dao.ClientDAO;
import com.example.dao.CityDAO;
import com.example.dao.CountryDAO;
import com.example.entity.Client;
import com.example.entity.City;
import com.example.entity.Country;
import com.example.entity.ClientType;

import javax.xml.bind.JAXBException;
import java.time.LocalDate;
import java.util.List;

public class ClientService {
    private final ClientDAO clientDAO;
    private final CityDAO cityDAO;
    private final CountryDAO countryDAO;
    private final XMLService xmlService;

    public ClientService() {
        this.clientDAO = new ClientDAO();
        this.cityDAO = new CityDAO();
        this.countryDAO = new CountryDAO();
        this.xmlService = new XMLService();
    }

    // CRUD Operations
    public void createClient(Client client) {
        // Ensure city and country exist in database
        if (client.getCountry() != null && client.getCountry().getId() == null) {
            Country existingCountry = countryDAO.getCountryByCode(client.getCountry().getCode());
            if (existingCountry == null) {
                countryDAO.saveCountry(client.getCountry());
            } else {
                client.setCountry(existingCountry);
            }
        }

        if (client.getCity() != null && client.getCity().getId() == null) {
            cityDAO.saveCity(client.getCity());
        }

        clientDAO.saveClient(client);
    }

    public Client getClient(Long id) {
        return clientDAO.getClient(id);
    }

    public List<Client> getAllClients() {
        return clientDAO.getAllClients();
    }

    public void updateClient(Client client) {
        clientDAO.updateClient(client);
    }

    public void deleteClient(Long id) {
        clientDAO.deleteClient(id);
    }

    // XML Operations
    public void importClientsFromXML(String filePath) throws JAXBException {
        List<Client> clients = xmlService.unmarshallClientsFromFile(filePath);
        for (Client client : clients) {
            // Check if client already exists by email
            Client existingClient = clientDAO.getClientByEmail(client.getEmail());
            if (existingClient == null) {
                createClient(client);
                System.out.println("Imported client: " + client.getFirstName() + " " + client.getLastName());
            } else {
                System.out.println("Client already exists: " + client.getEmail());
            }
        }
    }

    public void exportClientsToXML(String filePath) throws JAXBException {
        List<Client> clients = getAllClients();
        xmlService.marshallClientsToFile(clients, filePath);
        System.out.println("Exported " + clients.size() + " clients to " + filePath);
    }

    public String getClientsAsXMLString() throws JAXBException {
        List<Client> clients = getAllClients();
        return xmlService.marshallClientsToString(clients);
    }

    // Helper method to create sample data
    public void createSampleData() {
        // Create countries
        Country russia = new Country("Россия", "RU");
        countryDAO.saveCountry(russia);

        Country usa = new Country("США", "US");
        countryDAO.saveCountry(usa);

        // Create cities
        City moscow = new City("Москва", russia);
        cityDAO.saveCity(moscow);

        City spb = new City("Санкт-Петербург", russia);
        cityDAO.saveCity(spb);

        City newYork = new City("Нью-Йорк", usa);
        cityDAO.saveCity(newYork);

        // Create clients
        Client client1 = new Client("Иван", "Петров", LocalDate.of(1985, 3, 15),
                "ivan.petrov@email.com", "+7-905-123-4567", moscow, russia, ClientType.INDIVIDUAL);
        createClient(client1);

        Client client2 = new Client("Анна", "Сидорова", LocalDate.of(1990, 7, 22),
                "anna.sidorova@email.com", "+7-910-987-6543", spb, russia, ClientType.VIP);
        createClient(client2);

        Client client3 = new Client("John", "Doe", LocalDate.of(1988, 12, 5),
                "john.doe@email.com", "+1-555-123-4567", newYork, usa, ClientType.CORPORATE);
        createClient(client3);

        System.out.println("Sample data created successfully!");
    }
}
