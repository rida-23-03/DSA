class Solution {
    public int minimizeArrayValue(int[] nums) {
        int n=nums.length;
        long total=0;
        long ans=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
            long avg=(total+i)/(i+1);//celing avg is tot+count-1/count here ount is i+1
            ans=Math.max(ans,avg);            
        }
        return (int)ans;
    }
}