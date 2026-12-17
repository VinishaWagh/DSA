public class BitFundamentals {
    public static boolean checkIthBit(int n, int i) {
        return (n&(1<<i)) == 0 ? false : true;
    }
    public static boolean isOdd(int n) {
        return (n & 1) == 1;
    }
    public static boolean isPowerOfTwo(int n) {
        if(n <= 0) return false;
        return ((n & (n-1)) == 0) ? true : false;
    }
    public static int countSetBits(int n) {
        int count = 0;
        while(n > 0){
            if((n & 1) != 0) count++;
            n = (n >> 1);
        }
        return count;
    }
    public static int setRightmostUnsetBit(int n) {
        return (n | (n+1));
    }
    public static int[] swap(int a, int b) {
        a = a^b;
        b = a^b;
        a = a^b;
        return new int[]{a,b};
    }
    public static void main(String args[]){
        // System.out.println(checkIthBit(5, 3));
        // System.out.println(isOdd(3));
        // System.out.println(isPowerOfTwo(6));
        // System.out.println(countSetBits(6));
        // System.out.println(setRightmostUnsetBit(2));
        int [] ans = swap(5, 10);
        for(int n : ans){
            System.out.println(n);
        }

    }
}
