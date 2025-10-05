package Searching;

public class Search {

    public int linearSearch(int[] arr, int n, int key) {

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
    }

    public int BinarySearch(int[] arr, int n, int key) {
        int low = arr[0];
        int high = n - 1;
        while (low <= high) {
            int mid = (low + ((high - low )/ 2));
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                low = mid + 1;

            } else {
                high = mid - 1;
            }
        }

        return -1;
    }


    public int searchInsert( int arr[] , int n , int key){
 int low = arr[0];
 int high = n-1;
  while (low<= high) {
     int mid = low + ((high-low)/2);
     if ( arr[mid]== key){
        return mid;

     }
      if (arr[mid]<key)
{
low= mid+1;
}  
else{
    high=mid-1;
}
}

       return low;
    }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3,5, 6, 7, 8, 9 };
        Search s = new Search();
        System.out.println(s.linearSearch(arr, arr.length, 3));
        System.out.println(s.BinarySearch(arr, arr.length, 6));
        System.out.println(s.searchInsert(arr, arr.length, 4));
    }
}
