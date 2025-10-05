package Sorting;

public class SortThreeNumber {

    public static void sortthreeNumber(int arr[]) {
        int i = 0;
        int j = 0;
        int k = arr.length - 1;

        while (i <= k) {
            if (arr[i] == 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j++;
            } else if (arr[i] == 1) {
                i++;
            } else if(arr[i]==2) {
                int temp = arr[i];
                arr[i] = arr[k];
                arr[k] = temp;
                k--;

            }
        }
    }

    public static void printi(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "->");
        }

    }

    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 0, 0, 1, 2, 1, 0, 0, 2 };
        sortthreeNumber(arr);
        printi(arr);
    }
}
