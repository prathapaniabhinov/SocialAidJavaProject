package com.socialaid.sorting;

import com.socialaid.entities.Beneficiary;

public class UrgencySorter {


public static void quickSort(Beneficiary[] arr, int first, int last){

    int i, j;
    Beneficiary pivot, temp;

    if(first < last){

        i = first;
        j = last;
        pivot = arr[first];

        while(i < j){

            while(arr[i].getUrgency() >= pivot.getUrgency() && i < last)
                i++;

            while(arr[j].getUrgency() < pivot.getUrgency())
                j--;

            if(i < j){
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        arr[first] = arr[j];
        arr[j] = pivot;

        quickSort(arr, first, j - 1);
        quickSort(arr, j + 1, last);
    }
}


}
