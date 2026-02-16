// Find the min from rem right portion of the array and swap
package com.dsa.sortingAlgos;

import java.util.Arrays;

public class Selection {
  public static void selectionSort(int[] arr) {
    // code here
    int n = arr.length;
    
    for (int i=0; i<=n-2; i++) {
      int min = i;
      for (int j=i+1; j<=n-1; j++) {
        if (arr[j] < arr[min]) {
          min = j;
        }
      }
      
      int temp = arr[min];
      arr[min] = arr[i];
      arr[i] = temp;
    }
  }

  public static void main(String[] args) {
    int arr[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
    System.out.println("Array before sorting: " + Arrays.toString(arr));
    selectionSort(arr);
    System.out.println("Array after sorting: " + Arrays.toString(arr));
  }
}
