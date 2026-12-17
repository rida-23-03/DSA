class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        int[][] dir={{-1,0},{1,0},{0,-1},{0,1},{-1,-1},{-1,1},{1,-1},{1,1}};
        int[][] vis=new int[8][8];
        for(int[] x:queens){
            vis[x[0]][x[1]]=1;
        }
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<8;i++){
            int[] d=dir[i];

            int r=king[0]+d[0];
            int c=king[1]+d[1];

            while(r>=0 && r<8 && c>=0 && c<8){
                if(vis[r][c]==1){
                ans.add(Arrays.asList(r,c));
                break;
                }
                r+=d[0];
                c+=d[1];
            }

        }
        return ans;

    }
}