public class BasicArrays {    
    public static int sum(int arr[], int n) {
        int ans = 0;
        for(int i = 0; i < n; i++){
            ans += arr[i];
        }
        return ans;
    }
    public static int countOdd(int[] arr, int n) {
        int count = 0;
        for(int i = 0; i < n; i++){
            if(arr[i]%2 != 0){
                count++;
            }
        }
        return count;
    }   
    public static boolean arraySortedOrNot(int[] arr, int n) {
       for(int i = 1; i < n; i++){
            if(arr[i-1] >= arr[i]){
                return false;
            }
       }
       return true;
    } 
    public static void reverse(int[] arr, int n) {
        int i = 0;
        int j = n-1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int k = 0; k < n; k++){
            System.out.print(arr[k]+" ");
        }
    }
    public static void main(String[] args){
        int arr[] = {2, 4, 6, 9};
        // System.out.println(sum(arr, 5));
        // System.out.println(countOdd(arr, 5));
        // System.out.println(arraySortedOrNot(arr, 4));
        reverse(arr, 4);
        

    }
}
