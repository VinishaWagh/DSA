public class Problems {
    public static int minBitsFlip(int start, int goal) {
        int xor = start ^ goal;
        int count = 0;
        while(xor != 0){
            xor = xor & (xor-1);
            count++;
        }
        return count;
    }

    public static int singleNumber(int[] nums) {
        int xor = 0;
        for(int num : nums){
            xor = xor ^ num;
        }
        return xor;
    }

    public static int singleNumberII(int[] nums) {
        int number = 0;
        for(int i = 0; i < 32; i++){
            int count = 0;
            for(int num : nums){
                int bitVal = (num & (1 << i));
                if(bitVal != 0) count++;
            }
            if(count%3 == 1){
                number  = number | (1 << i);
            }
        }
        return number;
    }
    public static void main(String args[]){
        // System.out.println(minBitsFlip(10, 7));

        // int nums[] = {2, 2, 3, 4, 4 ,5 , 5, 1, 8, 9, 1, 8, 9};
        // System.out.println(singleNumber(nums));

        int nums[] = {2, 2, 2, 4, 5, 5, 5, 1, 9, 1, 1, 9, 9};
        System.out.println(singleNumberII(nums));
    }
}
