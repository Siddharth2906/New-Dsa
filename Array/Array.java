public class Array {
    public static void printarray(int arr[]) {
        // print array
        for (int i : arr) {
            System.out.print(i + "->");
        }
        System.err.println();
    }

    // remove evn integer

    public static int[] oddInteger(int arr[]) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                count++;
            }
        }

        int temparr[] = new int[count];
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                temparr[j] = arr[i];
                j++;
            }
        }
        return temparr;
    }

    // Reverse the array

    public static void reverseArray(int arr[], int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;

        }
    }

    // minimum value in array

    public static int minimumElement(int arr[]) {

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];

            }
        }

        return min;
    }

    // second maximum value in array

    public static int secondMaximum(int arr[]) {
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                secondmax = max;
            }
     
        }
               return secondmax;
    }

    // move all zeroes to end of an array with sequential manner

    // {0,2,3,4,0,,5,6}

    public static void moveZeroes(int arr[])
    {
        int j=0;
        for(int i =0;i<arr.length;i++ ){

            if (arr[i]!=0 && arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

            }
            if(arr[j]!=0 ){
                j++;
            }
        }
    }

    //resize  of an array
    
    public static int[] resize (int arr[], int capacity){

        int temp[]=new int[capacity];
        for(int i =0 ;i<arr.length;i++){
            temp[i]=arr[i];
        }
        return temp;
    }

    // find the missing number form 1 to n

    public static int missingNum(int arr[]){
        int n =arr.length+1;

        int sum=(n*(n+1/2));
        for (int i : arr) {
            sum=sum-arr[i];
        }
        return sum;
    }
    
//   palindrome 
   public static boolean palindrome(int arr[]){
    int start =0;
    int end= arr.length-1;
    while(start<end){
        if(arr[start]!=arr[end]){
            return false;
        }
        start++;
        end--;
    }
    return true;
   }
    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        printarray(arr);
        int newarr[] = oddInteger(arr);
        printarray(newarr);

    }

}