class Solution {
    public int[][] transpose(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        /*for(int i=0;i<n;i++){
            for(int j=i+1;j<m;j++){
                int temp=mat[i][j];
                mat[i][j]=mat[j][i];
                mat[j][i]=temp;
            }
        }*/ //thsi is for sqr matrix
        int[][] ans=new int[m][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[j][i]=mat[i][j];
            }
        }
        return ans;
    }
}