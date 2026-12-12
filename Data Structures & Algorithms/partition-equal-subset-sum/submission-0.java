class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += nums[i];
        }
        if(sum%2!=0) return false;
        sum = sum/2;
        int dp[][] = new int[n][sum+1];
        for(int i = 0; i <n; i++){
            Arrays.fill(dp[i] , -1);
        }
        return f(0 , nums , sum , dp);
    }
    boolean f(int idx , int[]nums , int sum , int[][]dp){
        if(sum==0){
            return true;
        }
        if(idx==nums.length){
            return false;
        }
        if(dp[idx][sum]!=-1) return dp[idx][sum]==1;
        boolean take = false;
        if(nums[idx] <= sum){
            take = f(idx + 1 , nums , sum - nums[idx] , dp);
        }
        boolean not = f(idx+1 , nums , sum , dp);
        boolean ans = take||not;
        dp[idx][sum] = ans?1:0;
        return ans;
    }
}
