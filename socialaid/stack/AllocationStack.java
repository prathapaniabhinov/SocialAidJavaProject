package com.socialaid.stack;

import java.util.Scanner;

public class AllocationStack {

    static final int max = 1000;
    String a[] = new String[max];
    int top;

    Scanner sc = new Scanner(System.in);

    public AllocationStack() {
        top = -1;
    }

    // PUSH (allocation record)
    public void push() {

        if (top == max - 1) {
            System.out.println("Stack is full");
            return;
        }

        System.out.println("Enter allocation record");
        System.out.print("Beneficiary ID: ");
        String id = sc.nextLine();

        System.out.print("Scheme: ");
        String scheme = sc.nextLine();

        String record = id + " | " + scheme;

        top++;
        a[top] = record;

        System.out.println("Allocation stored in audit trail");
    }

    // POP (undo allocation)
    public void pop() {

        if (top == -1) {
            System.out.println("Stack is empty");
        } 
        else {

            System.out.println("Undo allocation: " + a[top]);
            top--;
        }
    }

    // DISPLAY (audit history)
    public void display() {

        if (top == -1) {
            System.out.println("Cannot display, stack empty");
            return;
        }

        System.out.println("\n--- Audit Trail ---");

        for (int i = top; i >= 0; i--) {
            System.out.println(a[i]);
        }
    }
}