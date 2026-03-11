package com.socialaid.queue;

import java.util.Scanner;

public class ApplicationQueueMenu {

    static Scanner scanner = new Scanner(System.in);
    static ApplicationQueue queue = new ApplicationQueue();

    public static void showMenu(){

        int ch;

        do{

            System.out.println("\n--- Application Processing Queue ---");
            System.out.println("1 Enqueue Application");
            System.out.println("2 Dequeue Application");
            System.out.println("3 Display Queue");
            System.out.println("4 Back");
            System.out.print("Enter choice: ");

            ch = scanner.nextInt();

            switch(ch){

                case 1:
                    queue.enqueue();
                    break;

                case 2:
                    queue.dequeue();
                    break;

                case 3:
                    queue.display();
                    break;

                case 4:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        }while(ch != 4);

    }

}