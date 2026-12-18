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
    public static void main(String args[]){
        System.out.println(minBitsFlip(10, 7));
    }
}
