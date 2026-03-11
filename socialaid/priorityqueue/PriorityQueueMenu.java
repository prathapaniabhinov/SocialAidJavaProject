package com.socialaid.priorityqueue;

import java.util.Scanner;

public class PriorityQueueMenu {

    static Scanner scanner = new Scanner(System.in);

    public static void priorityMenu(){

        int ch;

        do{

            System.out.println("\n--- Emergency Priority Queue ---");
            System.out.println("1 Enqueue Emergency Aid");
            System.out.println("2 Dequeue Emergency Aid");
            System.out.println("3 Display Priority List");
            System.out.println("4 Back");

            ch = scanner.nextInt();

            switch(ch){

                case 1:
                    PriorityQueueService.enqueue();
                    break;

                case 2:
                    PriorityQueueService.dequeue();
                    break;

                case 3:
                    PriorityQueueService.display();
                    break;

            }

        }while(ch != 4);

    }

}