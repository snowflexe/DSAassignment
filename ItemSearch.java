/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.catcafe_management_system;

/**
 *
 * @author Acer
 */
import java.util.Scanner;

public class ItemSearch {

    // Helper: Convert ItemNode linked list to sorted array
    private static ItemNode[] toSortedArray(ItemNode headItem) {
        int size = 0;
        ItemNode current = headItem;
        while (current != null) {
            size++;
            current = current.next;
        }

        ItemNode[] data = new ItemNode[size];
        current = headItem;
        for (int i = 0; i < size; i++) {
            data[i] = current;
            current = current.next;
        }

        // Sort array in ascending order by itemID
        for (int x = 0; x < size; x++) {
            for (int y = x + 1; y < size; y++) {
                if (data[x].itemID.compareToIgnoreCase(data[y].itemID) > 0) {
                    ItemNode temp = data[x];
                    data[x] = data[y];
                    data[y] = temp;
                }
            }
        }
        return data;
    }

    // Binary Search by Item ID
    public static void binarySearchItemByID(ItemNode headItem, Scanner scanner) {
        if (headItem == null) {
            System.out.println("No items in inventory.");
            return;
        }

        ItemNode[] data = toSortedArray(headItem);
        int size = data.length;

        System.out.println("\nSorted list of item IDs:");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i].itemID + "\t");
        }

        System.out.print("\n\nEnter item ID to search: ");
        String searchValue = scanner.nextLine();

        int first = 0;
        int last = size - 1;
        int mid;
        int count = 0;

        while (first <= last) {
            count++;
            mid = (first + last) / 2;
            System.out.println("Value for mid: " + mid + " (" + data[mid].itemID + ")");

            int cmp = searchValue.compareToIgnoreCase(data[mid].itemID);
            if (cmp == 0) {
                System.out.println("\nFound!");
                System.out.println("Item Name: " + data[mid].itemName);
                System.out.println("Category: " + data[mid].category);
                System.out.println("Quantity: " + data[mid].stockQuantity);
                System.out.println("Price: RM" + String.format("%.2f", data[mid].price));
                System.out.println("Number of comparisons: " + count);
                return;
            } else if (cmp < 0) {
                last = mid - 1;
            } else {
                first = mid + 1;
            }
        }

        System.out.println("\nItem not found.");
        System.out.println("Number of comparisons: " + count);
    }
}