package com.socialaid.hashing;

import java.util.Scanner;
import java.util.HashMap;
import com.socialaid.entities.Beneficiary;

public class BeneficiaryHashing {

    static final int m = 20;
    static int a[] = new int[m];

    static Scanner s = new Scanner(System.in);

    // HashMap for full profile
    static HashMap<String, Beneficiary> map = new HashMap<>();

    static {
        for(int i=0;i<m;i++){
            a[i] = -1;
        }
    }

    // INSERT (Linear Probing)
    public static void insertion(){

        int key,k;

        System.out.println("Enter Beneficiary numeric ID:");
        key = s.nextInt();

        k = key % m;

        if(a[k] == -1){
            a[k] = key;
        }
        else{

            for(int i=0;i<m;i++){

                k = (key + i) % m;

                if(a[k] == -1){
                    a[k] = key;
                    return;
                }
            }

            System.out.println("Hash table full");
        }
    }

    // DELETE
    public static void deletion(){

        int key,k;

        System.out.println("Enter key for deletion:");
        key = s.nextInt();

        k = key % m;

        if(a[k] == key){
            a[k] = -1;
        }

        else{

            for(int i=0;i<m;i++){

                k = (key + i) % m;

                if(a[k] == key){
                    a[k] = -1;
                    return;
                }
            }

            System.out.println("Element not found");
        }
    }

    // SEARCH
    public static void search(){

        int key,k;

        System.out.println("Enter key:");
        key = s.nextInt();

        k = key % m;

        if(a[k] == key){
            System.out.println("Element found");
        }

        else{

            for(int i=0;i<m;i++){

                k = (key + i) % m;

                if(a[k] == key){
                    System.out.println("Found");
                    return;
                }
            }

            System.out.println("Not found");
        }
    }

    // DISPLAY
    public static void display(){

        for(int i=0;i<m;i++){

            if(a[i] != -1){
                System.out.println("Index "+i+" → "+a[i]);
            }
        }
    }

    // HashMap insert (store full profile)
    public static void storeProfile(Beneficiary b){

        map.put(b.getId(), b);

    }

    // HashMap search
    public static void searchProfile(String id){

        Beneficiary b = map.get(id);

        if(b == null)
            System.out.println("Profile not found");
        else
            System.out.println(b);

    }

}