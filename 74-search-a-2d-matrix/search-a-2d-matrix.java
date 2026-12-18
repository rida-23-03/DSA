class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int n=mat.length;
        int m=mat[0].length;
        int l=0,h=n*m-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            int r=mid/m;
            int c=mid%m;
            if(mat[r][c]==target) return true;
            else if(mat[r][c]<target) l=mid+1;
            else h=mid-1;
        }
        return false;
    }
}