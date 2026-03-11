package com.socialaid.hashing;

import java.util.Scanner;

public class HashingMenu {

    static Scanner sc = new Scanner(System.in);

    public static void menu(){

        int ch;

        do{

            System.out.println("\n--- Beneficiary Hashing ---");
            System.out.println("1 Insert Key");
            System.out.println("2 Delete Key");
            System.out.println("3 Search Key");
            System.out.println("4 Display Table");
            System.out.println("5 Back");

            ch = sc.nextInt();

            switch(ch){

                case 1:
                    BeneficiaryHashing.insertion();
                    break;

                case 2:
                    BeneficiaryHashing.deletion();
                    break;

                case 3:
                    BeneficiaryHashing.search();
                    break;

                case 4:
                    BeneficiaryHashing.display();
                    break;

            }

        }while(ch != 5);

    }
}