package com.dsa.sortingAlgos;

import java.util.Arrays;

public class InsertionSort {
  public static void insertionSort(int arr[]) {
    // Make room for the el in the sorted portion of the array, sorted portion starts from the single el
    int n = arr.length;
    
    for (int i=1; i<=n-1; i++) {
      int key = arr[i];
      
      int j = i-1;
      
      while (j >= 0 && arr[j] > key) {
        arr[j+1] = arr[j];
        j--;
      }
      
      arr[j+1] = key;
    } 
  }

  public static void main(String[] args) {
    int arr[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
    System.out.println("Array before sorting: " + Arrays.toString(arr));
    insertionSort(arr);
    System.out.println("Array after sorting: " + Arrays.toString(arr));
  }
}