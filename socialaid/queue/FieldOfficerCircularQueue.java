package com.socialaid.queue;

import java.util.Scanner;

public class FieldOfficerCircularQueue {

    static final int max = 100;
    int a[] = new int[max];

    int front = -1;
    int rear = -1;

    Scanner s = new Scanner(System.in);

    // ENQUEUE (Add Officer to Rotation)
    public void enqueue(){

        int n;

        if((rear + 1) % max == front){
            System.out.println("Queue is full");
            return;
        }

        System.out.print("Enter Field Officer ID number: ");
        n = s.nextInt();

        if(front == -1 && rear == -1){
            front = 0;
            rear = 0;
        }
        else{
            rear = (rear + 1) % max;
        }

        a[rear] = n;
    }


    // DEQUEUE (Assign Task to Officer)
    public void dequeue(){

        if(front == -1 && rear == -1){
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Task Assigned to Officer: O" + a[front]);

        if(front == rear){
            front = -1;
            rear = -1;
        }
        else{
            front = (front + 1) % max;
        }
    }


    // DISPLAY OFFICER ROTATION
    public void display(){

        if(front == -1){
            System.out.println("Cannot Display");
            return;
        }

        System.out.println("\n--- Field Officer Rotation ---");

        int i = front;

        while(true){

            System.out.println("Officer: O" + a[i]);

            if(i == rear)
                break;

            i = (i + 1) % max;
        }
    }

}