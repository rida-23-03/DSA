class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int ones=0;
        for(int x:nums){
            if(x==1) ones++;;
        }
        int count=0;
        for(int i=0;i<ones;i++){
            if(nums[i]==1){
                count++;
            }
        }
        int ans=ones-count;

        for(int i=ones;i<n+ones;i++){
            if(nums[i%n]==1) count++;
            if(nums[(i-ones)%n]==1) count--;

            ans=Math.min(ans,ones-count);
        }
        return ans;
    }
}