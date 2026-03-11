package com.socialaid.linkedlist;

import java.util.Scanner;

public class DistributionHistory {

    static DistributionNode start = null;
    static Scanner sc = new Scanner(System.in);

    // INSERT AT BEGINNING
    public static void insertBeg() {

        System.out.print("Enter Beneficiary ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Scheme: ");
        String scheme = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        DistributionNode newnode = new DistributionNode(id, scheme, date);

        newnode.next = start;
        start = newnode;
    }

    // INSERT AT END
    public static void insertEnd() {

        System.out.print("Enter Beneficiary ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Scheme: ");
        String scheme = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        DistributionNode newnode = new DistributionNode(id, scheme, date);

        if (start == null) {
            start = newnode;
            newnode.next=null;
        } else {

            DistributionNode ptr = start;

            while (ptr.next != null) {
                ptr = ptr.next;
               
            }

            ptr.next = newnode;
            newnode.next=null;
        }
    }

    // INSERT AT POSITION
    public static void insertPos() {

        System.out.print("Enter Beneficiary ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Scheme: ");
        String scheme = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        DistributionNode newnode = new DistributionNode(id, scheme, date);

        System.out.print("Enter position: ");
        int pos = sc.nextInt();
        sc.nextLine();

        DistributionNode ptr = start;
        DistributionNode pre = null;

        int x = 1;

        while (pos != x) {
            pre = ptr;
            ptr = ptr.next;
            x++;
        }

        pre.next = newnode;
        newnode.next = ptr;
    }

    // DELETE AT BEGINNING
    public static void deleteBeg() {

        if (start == null) {
            System.out.println("List is empty");
        } else {

            DistributionNode ptr = start;
            start = start.next;
            ptr.next = null;
        }
    }

    // DELETE AT END
    public static void deleteEnd() {

        if (start == null) {
            System.out.println("List is empty");
        } 
        else if (start.next == null) {   // only one node
            start = null;
        } 
        else {

            DistributionNode ptr = start;
            DistributionNode pre = null;

            while (ptr.next != null) {
                pre = ptr;
                ptr = ptr.next;
            }

            pre.next = null;
        }
    }

    // DELETE AT POSITION
    public static void deletePos() {

        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        DistributionNode ptr = start;
        DistributionNode pre = null;

        int x = 1;

        while (pos != x) {
            pre = ptr;
            ptr = ptr.next;
            x++;
        }

        pre.next = ptr.next;
    }

    // DISPLAY
    public static void display() {

        if (start == null) {
            System.out.println("No distribution history");
            return;
        }

        DistributionNode ptr = start;

        System.out.println("\n--- Distribution History ---");

        while (ptr != null) {

            System.out.println(
                    ptr.beneficiaryId + " | "
                            + ptr.schemeName + " | "
                            + ptr.date);

            ptr = ptr.next;
        }
    }
}