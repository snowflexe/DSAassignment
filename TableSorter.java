package com.mycompany.catcafe_management_system;

import java.util.Scanner;

public class TableSorter {

    // Display tables in a neat, aligned console table
    public static void displayTables(TableNode head) {
        if (head == null) {
            System.out.println("No tables available.");
            return;
        }

        System.out.printf("%-8s %-10s %-10s %-12s %-15s%n",
                "ID", "Table No.", "Capacity", "Status", "Zone");
        System.out.println("-----------------------------------------------------------");

        TableNode current = head;
        while (current != null) {
            System.out.printf("%-8s %-10d %-10d %-12s %-15s%n",
                    current.tableID,
                    current.tableNumber,
                    current.capacity,
                    current.status,
                    current.zone);
            current = current.next;
        }
    }

    // Bubble Sort on TableNode singly linked list (swap data fields, keep .next links safe)
    public static void sortTables(TableNode head, int sortChoice) {
        if (head == null || head.next == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            TableNode current = head;

            while (current.next != null) {
                boolean shouldSwap = false;

                switch (sortChoice) {
                    case 1: // Capacity (Low to High)
                        shouldSwap = current.capacity > current.next.capacity;
                        break;
                    case 2: // Table Number (Ascending)
                        shouldSwap = current.tableNumber > current.next.tableNumber;
                        break;
                    case 3: // Status (Alphabetical: Available -> Cleaning -> Occupied -> Reserved)
                        shouldSwap = current.status.compareToIgnoreCase(current.next.status) > 0;
                        break;
                    case 4: // Zone (Alphabetical: Cat Play Area -> Dining Only -> Quiet Zone)
                        shouldSwap = current.zone.compareToIgnoreCase(current.next.zone) > 0;
                        break;
                    default:
                        return;
                }

                if (shouldSwap) {
                    // Swap data between current and current.next
                    String tempID = current.tableID;
                    int tempNum = current.tableNumber;
                    int tempCap = current.capacity;
                    String tempStatus = current.status;
                    String tempZone = current.zone;

                    current.tableID = current.next.tableID;
                    current.tableNumber = current.next.tableNumber;
                    current.capacity = current.next.capacity;
                    current.status = current.next.status;
                    current.zone = current.next.zone;

                    current.next.tableID = tempID;
                    current.next.tableNumber = tempNum;
                    current.next.capacity = tempCap;
                    current.next.status = tempStatus;
                    current.next.zone = tempZone;

                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

  
    public static void runSortMenu(TableNode head, Scanner scanner) {
        int choice;

        do {
            System.out.println("\n--- CURRENT CAFE TABLES ---");
            displayTables(head);

            System.out.println("\n--- SORT CAFE TABLES ---");
            System.out.println("1. Sort by Capacity (Low to High)");
            System.out.println("2. Sort by Table Number (Ascending)");
            System.out.println("3. Sort by Status (A to Z)");
            System.out.println("4. Sort by Zone (A to Z)");
            System.out.println("0. Back / Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            if (choice == 1) {
                sortTables(head, 1);
                System.out.println("\n>>> Tables sorted by Capacity (Low to High) using Bubble Sort:");
                displayTables(head);
            } else if (choice == 2) {
                sortTables(head, 2);
                System.out.println("\n>>> Tables sorted by Table Number (Ascending) using Bubble Sort:");
                displayTables(head);
            } else if (choice == 3) {
                sortTables(head, 3);
                System.out.println("\n>>> Tables sorted by Status (A to Z) using Bubble Sort:");
                displayTables(head);
            } else if (choice == 4) {
                sortTables(head, 4);
                System.out.println("\n>>> Tables sorted by Zone (A to Z) using Bubble Sort:");
                displayTables(head);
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

        TableNode head = new TableNode("T001", 3, 4, "Occupied", "Cat Play Area");
        head.next = new TableNode("T002", 1, 6, "Reserved", "Dining Only");
        head.next.next = new TableNode("T003", 5, 2, "Available", "Quiet Zone");
        head.next.next.next = new TableNode("T004", 2, 4, "Cleaning", "Cat Play Area");
        head.next.next.next.next = new TableNode("T005", 4, 2, "Available", "Dining Only");

        runSortMenu(head, scanner);
        scanner.close();
    }
}