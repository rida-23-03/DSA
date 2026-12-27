class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n=nums.length;
        int l=1;
        int h=0;
        int div=0;
        for(int x:nums){
            h=Math.max(h,x);
        }
        while(l<=h){
            int mid=l+(h-l)/2;
            int sum=0;
            for(int i=0;i<n;i++){
                sum+=(nums[i]+mid-1)/mid;
            }
            if(sum<=threshold){
                div=mid;
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return div;
    }
}