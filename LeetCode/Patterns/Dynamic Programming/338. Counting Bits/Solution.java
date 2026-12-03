class Solution {
    public int[] countBits(int n) {
        int[] dp=new int[n+1];
        for(int i=0;i<=n;i++){
            dp[i]=dp[i/2]+(i%2);
        }
        return dp;
        
    }
}
// i / 2 = 6 / 2 = 3
// i % 2 = 6 % 2 = 0

// dp[6] = dp[3] + 0
//       = 2 + 0
//       = 2