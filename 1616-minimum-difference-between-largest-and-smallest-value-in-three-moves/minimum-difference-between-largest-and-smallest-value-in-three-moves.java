class Solution {
    public int minDifference(int[] nums) {
        int n=nums.length;
        if(n<=4) return 0;
        Arrays.sort(nums);
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<=3;i++){
            int diff=nums[n-1-(3-i)]-nums[i];
            ans=Math.min(ans,diff);
        }
        return ans;
    }
}