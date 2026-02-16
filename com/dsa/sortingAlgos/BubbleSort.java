// swap adjacent el n-1 times. 
package com.dsa.sortingAlgos;

import java.util.Arrays;

public class BubbleSort {
  public static void bubbleSort(int[] arr) {
    // code here
    int n = arr.length;
    boolean isSwapped = false;

    for (int i=n-1; i>=0; i--) {
      // with each iteration, the largest element gets bubbled to the end, so we do not need to compare that element redundantly
      for (int j=0; j<=i-1; j++) {
        if (arr[j] > arr[j+1]) {
          int t = arr[j+1];
          arr[j+1] = arr[j];
          arr[j] = t;
          isSwapped = true;
        }
      }

      if (!isSwapped) {
        // Done in order to reduce the best case complexity, when the arr is already sorted, to O(n) cause with one iteration of adjacent swapping, if we have'nt swapped, the array is already sorted
        break;
      }
    }

  }

  public static void main(String[] args) {
    int arr[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
    System.out.println("Array before sorting: " + Arrays.toString(arr));
    bubbleSort(arr);
    System.out.println("Array after sorting: " + Arrays.toString(arr));
  }
}
