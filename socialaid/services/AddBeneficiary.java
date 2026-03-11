package com.socialaid.services;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

import com.socialaid.entities.Beneficiary;
import com.socialaid.storage.BeneficiaryFileManager;
import com.socialaid.sorting.UrgencySorter;
import com.socialaid.analysis.SchemeCoverageAnalyzer;
import com.socialaid.linkedlist.DistributionHistory;
import com.socialaid.stack.AllocationStack;
import com.socialaid.queue.ApplicationQueueMenu;
import com.socialaid.queue.FieldOfficerCircularQueue;
import com.socialaid.priorityqueue.PriorityQueueMenu;
import com.socialaid.hashing.HashingMenu;
import com.socialaid.hashing.BeneficiaryHashing;

public class AddBeneficiary {

    private static Beneficiary[] beneficiaries = new Beneficiary[1000];
    private static int beneficiaryCount = 0;
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    static AllocationStack stack = new AllocationStack();
    static FieldOfficerCircularQueue officerQueue = new FieldOfficerCircularQueue();

    	public static void main(String[] args) throws InterruptedException {

        loadBeneficiariesFromCSV();

		System.out.println("\n\n\n");
		
		// Blinking star effect
		for(int i = 0; i < 5; i++) {
			System.out.print("  *  ");
			Thread.sleep(300);
		}
		System.out.println("\n");
		
		System.out.println("*************************************************************");
		System.out.println("*                                                           *");
		System.out.println("*     *** WELCOME TO SOCIALAID MANAGEMENT SYSTEM ***      *");
		System.out.println("*                                                           *");
		System.out.println("*************************************************************\n");
		
		Thread.sleep(800); // Wait a moment before showing the menu

        while (true) {
            System.out.println("\n==============================================");
            System.out.println("★     SOCIALAID: BENEFICIARY MANAGEMENT    ★");
            System.out.println("==============================================");
            System.out.println("  [1]  Add New Beneficiary");
            System.out.println("  [2]  Show All Beneficiaries");
            System.out.println("  [3]  Sort by Urgency");
            System.out.println("  [4]  Show Count");
            System.out.println("  [5]  Analyze Scheme Coverage");
            System.out.println("  [6]  Distribution History Menu");
            System.out.println("  [7]  Allocation Stack Menu");
            System.out.println("  [8]  Application Processing Queue");
            System.out.println("  [9]  Hashing Table");
            System.out.println("  [10] Emergency Priority Queue");
            System.out.println("  [11] Field Officer Rotation");
            System.out.println("  [12] Exit");
            System.out.println("----------------------------------------------");
            System.out.print("  ▶ Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addNewBeneficiary();
                    break;

                case 2:
                    showAllBeneficiaries();
                    break;

                case 3:
                    UrgencySorter.quickSort(beneficiaries, 0, beneficiaryCount - 1);
                    System.out.println("Beneficiaries sorted by urgency!");
                    showAllBeneficiaries();
                    break;

                case 4:
                    System.out.println("Total: " + beneficiaryCount);
                    break;

                case 5:
                    System.out.print("Enter Scheme (Food/Medical/Education/Pension): ");
                    String scheme = scanner.nextLine();

                    SchemeCoverageAnalyzer.analyzeCoverage(
                            beneficiaries,
                            beneficiaryCount,
                            scheme);
                    break;

                case 6:
                    distributionMenu();
                    break;

                case 7:
                    stackMenu();
                    break;

                case 8:
                    ApplicationQueueMenu.showMenu();
                    break;

                case 9:
                    HashingMenu.menu();
                    break;

                case 10:
                    PriorityQueueMenu.priorityMenu();
                    break;

                case 11:
                    fieldOfficerMenu();
                    break;

                case 12:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");

            }

        }

    }

    private static void loadBeneficiariesFromCSV() {
        try {
            File file = new File("data/beneficiaries.csv");
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }

                String[] data = line.split(",");
                if (data.length >= 6) {
                    String id = data[0];
                    String name = data[1];
                    String aadhaar = data[2];
                    int age = Integer.parseInt(data[3]);
                    double income = Double.parseDouble(data[4]);
                    String needType = data[5];

                    Beneficiary b = new Beneficiary(id, name, aadhaar, age, income, needType);
                    beneficiaries[beneficiaryCount++] = b;

                    // Update nextId
                    try {
                        int numId = Integer.parseInt(id.substring(1));
                        if (numId >= nextId) {
                            nextId = numId + 1;
                        }
                    } catch (Exception e) {}
                }
            }
            br.close();
            System.out.println("Loaded " + beneficiaryCount + " beneficiaries from CSV.");
        } catch (Exception e) {
            System.out.println("Error loading from CSV: " + e.getMessage());
        }
    }

    private static void fieldOfficerMenu() {

        int ch;

        do {

            System.out.println("\n--- Field Officer Rotation (Circular Queue) ---");
            System.out.println("1 Add Officer");
            System.out.println("2 Assign Task");
            System.out.println("3 Display Officers");
            System.out.println("4 Back");
            System.out.print("Enter choice: ");

            ch = scanner.nextInt();

            switch (ch) {

                case 1:
                    officerQueue.enqueue();
                    break;

                case 2:
                    officerQueue.dequeue();
                    break;

                case 3:
                    officerQueue.display();
                    break;

                case 4:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        } while (ch != 4);

    }

    private static void distributionMenu() {

        int ch;

        do {

            System.out.println("\n--- Distribution History Menu ---");
            System.out.println("1 Insert Beginning");
            System.out.println("2 Insert End");
            System.out.println("3 Insert Position");
            System.out.println("4 Delete Beginning");
            System.out.println("5 Delete End");
            System.out.println("6 Delete Position");
            System.out.println("7 Display");
            System.out.println("8 Back");
            System.out.print("Enter choice: ");

            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {

                case 1:
                    DistributionHistory.insertBeg();
                    break;

                case 2:
                    DistributionHistory.insertEnd();
                    break;

                case 3:
                    DistributionHistory.insertPos();
                    break;

                case 4:
                    DistributionHistory.deleteBeg();
                    break;

                case 5:
                    DistributionHistory.deleteEnd();
                    break;

                case 6:
                    DistributionHistory.deletePos();
                    break;

                case 7:
                    DistributionHistory.display();
                    break;

                case 8:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        } while (ch != 8);

    }

    private static void stackMenu() {

        int ch;

        do {

            System.out.println("\n--- Allocation Stack Menu ---");
            System.out.println("1 Push Allocation");
            System.out.println("2 Pop (Undo Allocation)");
            System.out.println("3 Display Audit Trail");
            System.out.println("4 Back");
            System.out.print("Enter choice: ");

            ch = scanner.nextInt();
            scanner.nextLine();

            switch (ch) {

                case 1:
                    stack.push();
                    break;

                case 2:
                    stack.pop();
                    break;

                case 3:
                    stack.display();
                    break;

                case 4:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        } while (ch != 4);

    }

    private static void addNewBeneficiary() {

        if (beneficiaryCount >= 1000) {
            System.out.println("Maximum beneficiaries reached!");
            return;
        }

        System.out.print("Enter Aadhaar Number: ");
        String aadhaar = scanner.nextLine();

        if (aadhaar.length() != 12) {
            System.out.println("Aadhaar must be exactly 12 digits!");
            return;
        }

        for (int i = 0; i < beneficiaryCount; i++) {
            if (beneficiaries[i].getAadhaar().equals(aadhaar)) {
                System.out.println("Aadhaar already registered!");
                return;
            }
        }

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();

        System.out.print("Monthly Income: ");
        double income = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Need (Medical/Food/Education/Pension): ");
        String needType = scanner.nextLine();

        String id = "B" + String.format("%03d", nextId++);

        Beneficiary b = new Beneficiary(id, name, aadhaar, age, income, needType);

        beneficiaries[beneficiaryCount++] = b;

        System.out.println("Beneficiary Added: " + b);

        BeneficiaryFileManager fm = new BeneficiaryFileManager();

        try {
            fm.saveBeneficiary(b);
        } catch (Exception e) {
            System.out.println("File Error");
        }

    }

    private static void showAllBeneficiaries() {

        if (beneficiaryCount == 0) {
            System.out.println("No beneficiaries!");
            return;
        }

        System.out.println("\n--- BENEFICIARIES (" + beneficiaryCount + ") ---");

        for (int i = 0; i < beneficiaryCount; i++) {
            System.out.println((i + 1) + ". " + beneficiaries[i]);
        }

    }

}