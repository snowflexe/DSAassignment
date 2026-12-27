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

public class VisitorSearch {

    // Helper: Convert VisitorNode linked list to sorted array
    private static VisitorNode[] toSortedVisitorArray(VisitorNode headVisitor) {
        int size = 0;
        VisitorNode current = headVisitor;
        while (current != null) {
            size++;
            current = current.next;
        }

        VisitorNode[] data = new VisitorNode[size];
        current = headVisitor;
        for (int i = 0; i < size; i++) {
            data[i] = current;
            current = current.next;
        }

        // Sort array in ascending order by visitorID
        for (int x = 0; x < size; x++) {
            for (int y = x + 1; y < size; y++) {
                if (data[x].visitorID.compareToIgnoreCase(data[y].visitorID) > 0) {
                    VisitorNode temp = data[x];
                    data[x] = data[y];
                    data[y] = temp;
                }
            }
        }
        return data;
    }

    // Binary Search by Visitor ID
    public static void binarySearchVisitorByID(VisitorNode headVisitor, Scanner scanner) {
        if (headVisitor == null) {
            System.out.println("No visitors registered.");
            return;
        }

        VisitorNode[] data = toSortedVisitorArray(headVisitor);
        int size = data.length;

        System.out.println("\nSorted list of visitor IDs:");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i].visitorID + "\t");
        }

        System.out.print("\n\nEnter visitor ID to search: ");
        String searchValue = scanner.nextLine();

        int first = 0;
        int last = size - 1;
        int mid;
        int count = 0;

        while (first <= last) {
            count++;
            mid = (first + last) / 2;
            System.out.println("Value for mid: " + mid + " (" + data[mid].visitorID + ")");

            int cmp = searchValue.compareToIgnoreCase(data[mid].visitorID);
            if (cmp == 0) {
                System.out.println("\nFound!");
                System.out.println("Name: " + data[mid].name);
                System.out.println("Phone: " + data[mid].phone);
                System.out.println("Party Size: " + data[mid].partySize);
                System.out.println("Number of comparisons: " + count);
                return;
            } else if (cmp < 0) {
                last = mid - 1;
            } else {
                first = mid + 1;
            }
        }

        System.out.println("\nVisitor not found.");
        System.out.println("Number of comparisons: " + count);
    }
}