package Sorting;

public class Sorting {
  // inserion sort

  public void insertionSort(int arr[]) {
    int n = arr.length;

    for (int i = 1; i < n; i++) {
      int temp = arr[i];
      int j = i - 1;

      while (j >= 0 && arr[j] > temp) {
        arr[j + 1] = arr[j];
        j = j - 1;
      }
      arr[j + 1] = temp;

    }
  }

  // Selection sort
  public void selectionSort(int arr[]) {
    int n = arr.length;

    for (int i = 0; i < n; i++) {
      int min = i;
      for (int j = i + 1; j < n; j++) {
        if (arr[min] > arr[j]) {
          min = j;
        }
      }
      int temp = arr[min];
      arr[min] = arr[i];
      arr[i] = temp;
    }
  }

  // Merge two sorted array
  public int[] mergeArray(int arr1[], int arr2[]) {
    int n = arr1.length;
    int m = arr2.length;
    int result[] = new int[m + n];
    int i = 0;
    int k = 0;
    int j = 0;
    while (i < n && j < m) {
      if (arr1[i] < arr2[j]) {
        result[k] = arr1[i];
        i++;
      } else {
        result[k] = arr2[j];
        j++;
      }
      k++;
    }

    while (i < n) {
      result[k] = arr1[i];
      i++;
      k++;
    }
    while (j < m) {
      result[k] = arr2[j];
      j++;
      k++;
    }
    return result;
  }

  // bubble sort
  public void bubbleSort(int[] arr, int n) {
    boolean isSwapped;
    for (int i = 0; i < n; i++) {
      isSwapped = false;
      for (int k = 0; k < n - 1 - i; k++) {
        if (arr[k] > arr[k + 1]) {
          int temp = arr[k];
          arr[k] = arr[k + 1];
          arr[k + 1] = temp;
          isSwapped = true;

        }

      }
      if (isSwapped == false) {
        break;
      }
    }

  }

  // swap function
  public void swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
  }

  // print function
  public void printi(int[] arr, int n) {
    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + "->");
    }
  }

  // partion for Quick sort

  public int partition(int arr[], int low, int high) {

    int pivot = arr[high];
    int i = low;
    int j = low;
    while (i <= high) {
      if (arr[i] <= pivot) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        j++;
      }

      i++;
    }

    return j - 1;

  }

  public void quickSort(int arr[],int low ,int high){
 if(low<high){
    int p=partition(arr, low, high);
   quickSort(arr, low, p-1);
   quickSort(arr, p+1, high);
 }


  }

  public static void main(String[] args) {
    int[] arr = { 4, 2, 7, 8, 9, 21, 1, 3 };
    Sorting s = new Sorting();
    // s.bubbleSort(arr, arr.length);
    // s.insertionSort(arr);
    s.quickSort(arr, 0, arr.length-1);
    // s.selectionSort(arr);
    s.printi(arr, arr.length);
  }
}
