class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        int[] ans=new int[n*m];
        boolean c=true;
        int i=0,j=0;
        for(int k=0;k<n*m;k++){
            ans[k]=mat[i][j];
            if(c){
                if(j==m-1){
                    i++;
                    c=false;
                }
                else if(i==0){
                    j++;
                    c=false;
                }
                else{
                    i--;
                    j++;
                }
            }
            else{
                if(i==n-1){
                    j++;
                    c=true;
                }
                else if(j==0){
                    i++;
                    c=true;
                }
                else{
                    i++;
                    j--;
                }
            }
        }
        return ans;

    }
}