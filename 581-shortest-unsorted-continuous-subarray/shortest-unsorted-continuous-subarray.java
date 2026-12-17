class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int[] sufmin=new int[n];
        sufmin[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            sufmin[i]=Math.min(nums[i],sufmin[i+1]);
        }
        int l=-1,r=-1;
        for(int i=0;i<n-1;i++){
            if(nums[i]>sufmin[i+1]){
                l=i;
                break;
            }
        }
        int max=nums[0];
        for(int i=1;i<n;i++){
            max=Math.max(max,nums[i]);
            if(nums[i]<max){
                r=i;
            }
        }
        if(l==-1) return 0;
        return r-l+1;
    }
}