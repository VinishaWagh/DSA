public class test{
    public static void main(String args[]){
        int nums[] = {1, 3, 6, 63, 67, 3};
        int K = 3;
        int count = 0;
        int mini = Integer.MAX_VALUE;

        for(int i = 0; i < K; i++){
            for(int j = i+1; j < i+K; j++){
                if(i < j && j <= i+K){
                    count += nums[i]*nums[j];
                }
                mini = Math.min(mini, count);
            }
        }
        System.out.println(mini);
    }
}