package com.mycompany.catcafe_management_system;

import java.util.Scanner;

public class ItemSorter {

    // Display items in a neat, aligned console table
    public static void displayItems(ItemNode head) {
        if (head == null) {
            System.out.println("No items available.");
            return;
        }

        System.out.printf("%-6s %-22s %-15s %-12s %-5s%n",
                "ID", "Item Name", "Category", "Price (RM)", "Stock");
        System.out.println("---------------------------------------------------------------");

        ItemNode current = head;
        while (current != null) {
            System.out.printf("%-6s %-22s %-15s %-12.2f %-5d%n",
                    current.itemID,
                    current.itemName,
                    current.category,
                    current.price,
                    current.stockQuantity);
            current = current.next;
        }
    }

    // Bubble Sort on ItemNode singly linked list
    public static void sortItems(ItemNode head, int sortChoice) {
        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            ItemNode current = head;

            while (current.next != null) {
                boolean shouldSwap = false;

                switch (sortChoice) {
                    case 1: // Price (Low to High)
                        shouldSwap = current.price > current.next.price;
                        break;
                    case 2: // Stock Quantity (Low to High)
                        shouldSwap = current.stockQuantity > current.next.stockQuantity;
                        break;
                    case 3: // Item Name (A to Z)
                        shouldSwap = current.itemName.compareToIgnoreCase(current.next.itemName) > 0;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        return;
                }

                if (shouldSwap) {
                    // Swap data between current and current.next
                    String tempID = current.itemID;
                    String tempName = current.itemName;
                    String tempCat = current.category;
                    double tempPrice = current.price;
                    int tempStock = current.stockQuantity;

                    current.itemID = current.next.itemID;
                    current.itemName = current.next.itemName;
                    current.category = current.next.category;
                    current.price = current.next.price;
                    current.stockQuantity = current.next.stockQuantity;

                    current.next.itemID = tempID;
                    current.next.itemName = tempName;
                    current.next.category = tempCat;
                    current.next.price = tempPrice;
                    current.next.stockQuantity = tempStock;

                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    // Menu method to call from your group's main class
    public static void runSortMenu(ItemNode head, Scanner scanner) {
        int choice;

        do {
            System.out.println("\n--- CURRENT MENU / SHOP ITEMS ---");
            displayItems(head);

            System.out.println("\n--- SORT MENU ITEMS ---");
            System.out.println("1. Sort by Price (Low to High)");
            System.out.println("2. Sort by Stock Quantity (Low to High)");
            System.out.println("3. Sort by Item Name (A to Z)");
            System.out.println("0. Back / Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            if (choice == 1) {
                sortItems(head, 1);
                System.out.println("\n>>> Items sorted by Price (Low to High) using Bubble Sort:");
                displayItems(head);
            } else if (choice == 2) {
                sortItems(head, 2);
                System.out.println("\n>>> Items sorted by Stock Quantity (Low to High) using Bubble Sort:");
                displayItems(head);
            } else if (choice == 3) {
                sortItems(head, 3);
                System.out.println("\n>>> Items sorted by Item Name (A to Z) using Bubble Sort:");
                displayItems(head);
            } else if (choice == 0) {
                System.out.println("Returning to main menu...");
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);
    }

    // Temporary main FOR DUMMY DATA
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create sample ItemNode linked list
        ItemNode head = new ItemNode("I001", "Matcha Latte", "Visitor Food", 12.50, 15);
        head.next = new ItemNode("I002", "Salmon Cat Treat", "Cat Food", 8.00, 40);
        head.next.next = new ItemNode("I003", "Feather Wand Toy", "Toy", 15.90, 8);
        head.next.next.next = new ItemNode("I004", "Cat Mug", "Merch", 25.00, 10);
        head.next.next.next.next = new ItemNode("I005", "Tuna Sandwich", "Visitor Food", 10.00, 20);

        runSortMenu(head, scanner);
        scanner.close();
    }
}

