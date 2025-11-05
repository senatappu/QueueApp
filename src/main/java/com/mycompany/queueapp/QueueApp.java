package com.mycompany.queueapp;

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class QueueApp {

     public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice, x, z, position = -1, index = 0;

        while (true) {
            System.out.println("-----Queue Operations-----");
            System.out.println("---Menu---");
            System.out.println("1. Create Queue\n2. Insert element\n3. Delete element\n4. Search element\n5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Queue is Created!!!!");
                    break;

                case 2:
                    System.out.print("Enter the element to insert into the queue: ");
                    x = sc.nextInt();
                    q.offer(x);

                    System.out.print("Current queue elements after insertion: ");
                    for (Integer element : q) {
                        System.out.print(element + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    q.poll();
                    System.out.print("Current queue elements after deletion: ");
                    for (Integer element : q) {
                        System.out.print(element + " ");
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Enter the element to search: ");
                    z = sc.nextInt();
                    position = -1;
                    index = 0;

                    for (Integer element : q) {
                        if (element.equals(z)) {
                            position = index;
                            break;
                        }
                        index++;
                    }

                    if (position != -1) {
                        System.out.println("Element found in the queue at position " + position);
                    } else {
                        System.out.println("Element not found in the queue.");
                    }
                    break;

                case 5:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}
