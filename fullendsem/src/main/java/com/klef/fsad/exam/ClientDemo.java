package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class ClientDemo {

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }
}

@Component
class InventoryRunner implements CommandLineRunner {

    private final InventoryRepository inventoryRepository;

    InventoryRunner(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public void run(String... args) {
        try (Scanner scanner = new Scanner(System.in)) {
            insertInventoryData(scanner);
            deleteInventoryData(scanner);
        }
    }

    private void insertInventoryData(Scanner scanner) {
        System.out.println("Enter inventory name:");
        String name = scanner.nextLine();

        System.out.println("Enter description:");
        String description = scanner.nextLine();

        System.out.println("Enter date (yyyy-mm-dd):");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.println("Enter status:");
        String status = scanner.nextLine();

        System.out.println("Enter quantity:");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter price:");
        double price = Double.parseDouble(scanner.nextLine());

        Inventory inventory = new Inventory(
                name,
                description,
                date,
                status,
                quantity,
                price
        );

        Inventory savedInventory = inventoryRepository.save(inventory);
        System.out.println("Data inserted successfully: " + savedInventory);
        System.out.println("Generated ID: " + savedInventory.getId());
    }

    private void deleteInventoryData(Scanner scanner) {
        System.out.println("Enter the ID to delete:");
        Long id = Long.parseLong(scanner.nextLine());

        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
            System.out.println("Data deleted successfully for ID: " + id);
        } else {
            System.out.println("No record found for ID: " + id);
        }
    }
}
