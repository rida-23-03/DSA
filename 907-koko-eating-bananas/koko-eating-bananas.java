class Solution {
    public int minEatingSpeed(int[] piles, int ho) {
        int n=piles.length;
        int l=1;
        int h=0;
        for(int x:piles){
            h=Math.max(h,x);
        }
        while(l<=h){
            int mid=l+(h-l)/2;
            long sum=0;
            for(int i=0;i<n;i++){
                sum+=(piles[i]+mid-1)/mid;
            }
            if(sum<=ho){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
}