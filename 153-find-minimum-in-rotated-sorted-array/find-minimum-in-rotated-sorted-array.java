class Solution {
    public int findMin(int[] nums) {
        int minv=Integer.MAX_VALUE;
        int n=nums.length;
        int l=0,h=n-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[l]<=nums[mid]){
                if(nums[l]<minv){
                    minv=nums[l];
                }
                l=mid+1;
            }
            else{
                if(nums[mid]<minv){
                    minv=nums[mid];
                }
                h=mid-1;
            }
        }
           return minv;    
    }
}