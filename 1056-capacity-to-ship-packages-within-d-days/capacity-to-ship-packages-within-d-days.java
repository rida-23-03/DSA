class Solution {
    public int f(int n,int[] nums,int mid,int days){
        int daystoship=1;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum>mid){
                daystoship++;
                sum=nums[i];
            }
        }
        return daystoship;
    }
    public int shipWithinDays(int[] nums, int days) {
        int n=nums.length;
        int l=0,h=0;
        int sum=0;
        for(int x:nums){
            l=Math.max(l,x);
            sum+=x;
        }
        h=sum;
        while(l<=h){
            int mid=l+(h-l)/2;
            int daystoship=f(n,nums,mid,days);
            if(daystoship>days){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return l;
    }
}