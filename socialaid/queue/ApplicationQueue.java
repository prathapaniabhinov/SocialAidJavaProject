package com.socialaid.queue;

import java.util.Scanner;

public class ApplicationQueue {

    static final int max = 100;
    int a[] = new int[max];

    int front = -1;
    int rear = -1;

    Scanner s = new Scanner(System.in);

    // ENQUEUE (Insert Application)
    public void enqueue(){

        int n;

        if(rear == max-1){
            System.out.println("Queue is full");
            return;
        }
        else if(front == -1 && rear == -1){
            front = 0;
            rear = 0;
        }
        else{
            rear++;
        }

        System.out.print("Enter Beneficiary ID number: ");
        n = s.nextInt();

        a[rear] = n;
    }


    // DEQUEUE (Process Application)
    public void dequeue(){

        if(front == -1 && rear == -1){
            System.out.println("Cannot delete");
            return;
        }

        System.out.println("Processed Application: " + a[front]);

        if(front == rear){
            front = -1;
            rear = -1;
        }
        else{
            front++;
        }
    }


    // DISPLAY QUEUE
    public void display(){

        int i;

        if(front == -1 && rear == -1){
            System.out.println("Cannot Display");
            return;
        }

        System.out.println("\n--- Application Queue ---");

        for(i = front; i <= rear; i++){
            System.out.println("Application: B00" + a[i]);
        }
    }

}