class Solution {
    public int f(int n,int[] nums,int mid,int k){
        int consflo=0,boq=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=mid){
                consflo++;
                if(consflo==k){
                    consflo=0;
                    boq++;
                }
            }
            else{
                consflo=0;
            }
        }
        return boq;
    }
    public int minDays(int[] nums, int m, int k) {
        int n=nums.length;
        if((long)m*k>n) return -1;
        int l=1;
        int h=0;
        for(int x:nums){
            h=Math.max(h,x);
        }
        while(l<=h){
            int mid=l+(h-l)/2;
            int boq=f(n,nums,mid,k);
            if(boq<m){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return l;
    }
}