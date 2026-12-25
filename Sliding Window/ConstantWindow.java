public class ConstantWindow {
    public static int maxScore(int[] cardScore, int k) {
        int n = cardScore.length;
        int prefixSum[] = new int[n+1];
        int suffixSum[] = new int[n+1];

        for(int i = 1; i < n; i++){
            prefixSum[i] = cardScore[i-1] + prefixSum[i-1];
            suffixSum[i] = cardScore[n-i] + suffixSum[i-1];
        }

        int maxScore = 0;
        for(int idx = 0; idx <= k; idx++){
            maxScore = Math.max(maxScore, prefixSum[idx]+suffixSum[k-idx]);
        }
        return maxScore;

    }
    public static void main(String args[]){
        int[] cardScore = {1, 2, 3, 4, 5, 6};
        int k = 3;

        System.out.println(maxScore(cardScore, k));
    }
}
