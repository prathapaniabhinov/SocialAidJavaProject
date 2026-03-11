package com.socialaid.priorityqueue;

import java.util.Scanner;

public class PriorityQueueService {

    static PriorityNode start = null;
    static Scanner s = new Scanner(System.in);

    // ENQUEUE (Insert with priority - MAX priority first)
    public static void enqueue(){

        PriorityNode newnode = new PriorityNode();

        System.out.println("Enter urgency priority:");
        newnode.id = s.nextInt();

        if(start == null){
            start = newnode;
            newnode.next = null;
        }

        else if(newnode.id > start.id){

            newnode.next = start;
            start = newnode;

        }

        else{

            PriorityNode ptr = start;
            PriorityNode pre = null;

            while(ptr != null && ptr.id >= newnode.id){

                pre = ptr;
                ptr = ptr.next;

            }

            pre.next = newnode;
            newnode.next = ptr;

        }
    }

    // DEQUEUE (delete highest priority)
    public static void dequeue(){

        if(start == null){

            System.out.println("Empty");
            return;

        }

        PriorityNode ptr = start;

        start = start.next;

        ptr.next = null;

        System.out.println("Processed emergency priority: " + ptr.id);

    }

    // DISPLAY
    public static void display(){

        if(start == null){

            System.out.println("Empty");

        }

        else{

            PriorityNode ptr = start;

            while(ptr != null){

                System.out.println("Priority: " + ptr.id);

                ptr = ptr.next;

            }

        }
    }

}