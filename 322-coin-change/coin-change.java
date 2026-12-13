class Solution {
    public int f(int amt,int[] coins,int[] dp){
        if(amt==0) return 0;
        if(amt<0) return Integer.MAX_VALUE;
        if(dp[amt]!=-1) return dp[amt];
        int min=Integer.MAX_VALUE;

        for(int coin:coins){
            int res=f(amt-coin,coins,dp);
            if(res!=Integer.MAX_VALUE)
                min=Math.min(min,res+1);
        }
        return dp[amt]=min;
    }
    public int coinChange(int[] coins, int amount) {
        int[] dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int ans=f(amount,coins,dp);
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}
//this is bottom up approach tabulation 