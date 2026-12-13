class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        int max = 0;
        Set<String>w = new HashSet<>(wordDict);
        for(String word : wordDict){
             max = Math.max(max , word.length());
        }
        int dp[] = new int[n+1];
        Arrays.fill(dp , -1);
         return f(n , s , w , dp , max);
    }
    boolean f(int idx , String s , Set<String>w , int[]dp , int max){
        if(idx==0) return true;
        if(dp[idx]!=-1) return dp[idx]==1;
        for(int j = idx - 1; j>= Math.max(0 , idx-max); j--){
            if(f(j , s , w , dp, max) && w.contains(s.substring(j ,  idx))){
                dp[idx]=1;
                return true;
            }
        }
        dp[idx]=0;
        return false;
    }
}
