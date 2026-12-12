class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int dp[][] = new int[n][amount+1];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i] , -1);
        }
        int ans = f(0 , coins , amount , dp);
            return ans == Integer.MAX_VALUE?-1:ans;
        
    }
    int f(int idx , int[]coins , int amount , int[][]dp){
        if(amount==0){
            return 0;
        }
        if(idx==coins.length){
           return Integer.MAX_VALUE;
        }
        if(dp[idx][amount]!=-1) return dp[idx][amount];
        int take = Integer.MAX_VALUE;
        if(coins[idx] <= amount){
            int res = f(idx , coins , amount - coins[idx] , dp);
            if(res!=Integer.MAX_VALUE){
                take = 1 + res;
            }
        }

        int not = f(idx+1 , coins, amount , dp);
        int ans= Math.min(take , not);
        return dp[idx][amount] = ans;
    }
}
