
import com.example.dao.HibernateUtil;
import com.example.entity.Client;
import com.example.service.ClientService;

import javax.xml.bind.JAXBException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final ClientService clientService = new ClientService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Система управления клиентами ===");
        System.out.println("Используется SQLite + Hibernate + JAXB");

        try {
            // Initialize sample data
            createSampleDataIfNeeded();

            // Main menu
            showMenu();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
            scanner.close();
        }
    }

    private static void createSampleDataIfNeeded() {
        List<Client> clients = clientService.getAllClients();
        if (clients.isEmpty()) {
            System.out.println("База данных пуста. Создаём тестовые данные...");
            clientService.createSampleData();
        }
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Показать всех клиентов");
            System.out.println("2. Найти клиента по ID");
            System.out.println("3. Экспортировать клиентов в XML");
            System.out.println("4. Импортировать клиентов из XML");
            System.out.println("5. Показать клиентов в формате XML");
            System.out.println("6. Удалить клиента");
            System.out.println("7. Создать тестовые данные");
            System.out.println("0. Выход");
            System.out.print("Выберите опцию: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        showAllClients();
                        break;
                    case 2:
                        findClientById();
                        break;
                    case 3:
                        exportToXML();
                        break;
                    case 4:
                        importFromXML();
                        break;
                    case 5:
                        showClientsAsXML();
                        break;
                    case 6:
                        deleteClient();
                        break;
                    case 7:
                        clientService.createSampleData();
                        break;
                    case 0:
                        System.out.println("До свидания!");
                        return;
                    default:
                        System.out.println("Неверная опция!");
                }
            } catch (Exception e) {
                System.err.println("Ошибка: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void showAllClients() {
        List<Client> clients = clientService.getAllClients();
        System.out.println("\n=== ВСЕ КЛИЕНТЫ ===");
        if (clients.isEmpty()) {
            System.out.println("Клиенты не найдены.");
        } else {
            for (Client client : clients) {
                printClientInfo(client);
            }
        }
    }

    private static void findClientById() {
        System.out.print("Введите ID клиента: ");
        Long id = scanner.nextLong();
        
        Client client = clientService.getClient(id);
        if (client != null) {
            System.out.println("\n=== ИНФОРМАЦИЯ О КЛИЕНТЕ ===");
            printClientInfo(client);
        } else {
            System.out.println("Клиент с ID " + id + " не найден.");
        }
    }

    private static void exportToXML() throws JAXBException {
        System.out.print("Введите путь для сохранения XML файла (по умолчанию: exported_clients.xml): ");
        String filePath = scanner.nextLine().trim();
        if (filePath.isEmpty()) {
            filePath = "exported_clients.xml";
        }
        
        clientService.exportClientsToXML(filePath);
        System.out.println("Клиенты успешно экспортированы в " + filePath);
    }

    private static void importFromXML() throws JAXBException {
        System.out.print("Введите путь к XML файлу (по умолчанию: src/main/resources/clients.xml): ");
        String filePath = scanner.nextLine().trim();
        if (filePath.isEmpty()) {
            filePath = "src/main/resources/clients.xml";
        }
        
        clientService.importClientsFromXML(filePath);
        System.out.println("Импорт завершён.");
    }

    private static void showClientsAsXML() throws JAXBException {
        System.out.println("\n=== КЛИЕНТЫ В ФОРМАТЕ XML ===");
        String xmlData = clientService.getClientsAsXMLString();
        System.out.println(xmlData);
    }

    private static void deleteClient() {
        System.out.print("Введите ID клиента для удаления: ");
        Long id = scanner.nextLong();
        
        Client client = clientService.getClient(id);
        if (client != null) {
            clientService.deleteClient(id);
            System.out.println("Клиент удалён: " + client.getFirstName() + " " + client.getLastName());
        } else {
            System.out.println("Клиент с ID " + id + " не найден.");
        }
    }

    private static void printClientInfo(Client client) {
        System.out.println("ID: " + client.getId());
        System.out.println("Имя: " + client.getFirstName() + " " + client.getLastName());
        System.out.println("Дата рождения: " + client.getBirthDate());
        System.out.println("Email: " + client.getEmail());
        System.out.println("Телефон: " + client.getPhone());
        System.out.println("Город: " + (client.getCity() != null ? client.getCity().getName() : "N/A"));
        System.out.println("Страна: " + (client.getCountry() != null ? client.getCountry().getName() : "N/A"));
        System.out.println("Тип клиента: " + client.getClientType());
        System.out.println("---");
    }
}
