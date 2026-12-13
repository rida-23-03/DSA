class Solution {
    int f(int i,int[] nums,int[] dp){
        if(i==0) return nums[0];
        if(dp[i]!=-1) return dp[i];
        int notrob=0+f(i-1,nums,dp);
        int rob=nums[i];
        if(i>=2) rob+=f(i-2,nums,dp);
        return dp[i]=Math.max(rob,notrob);
    }

    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int[] t1=new int[n-1];//dividing array into two with first ele inclu last ele exclu
        int[] t2=new int[n-1];//here add last exclude first.
        for(int i=0;i<=n-2;i++){
            t1[i]=nums[i];
        }
        for(int i=1;i<=n-1;i++){
            t2[i-1]=nums[i];
        }
        int[] dp=new int[n-1];
        Arrays.fill(dp,-1);
        int a=f(n-2,t1,dp);
        Arrays.fill(dp,-1);
        int b=f(n-2,t2,dp);
        return Math.max(a,b);

    }
}