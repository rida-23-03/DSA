class Solution {
    public int findparent(int node,int[] parent){
        if(parent[node]==node){
            return node;
        }
        return parent[node]=findparent(parent[node],parent);
    }
    public void union(int pu,int pv,int[] parent,int[] rank){
        if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pu]>rank[pv]){
            parent[pv]=pu;
        }
        else{
            parent[pu]=pv;
            rank[pv]++;
        }
    }
    public int makeConnected(int n, int[][] edges) {
        int[] parent=new int[n];
        int[] rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int extra=0;
        for(int[] x:edges){
            int pu=findparent(x[0],parent);
            int pv=findparent(x[1],parent);
            if(pu==pv){
                extra++;
            }
            else if(pu!=pv){
                union(pu,pv,parent,rank);
            }
        }
        int comp=0;
        for(int i=0;i<n;i++){
            if(parent[i]==i){
                comp++;
            }
        }
        if(extra>=comp-1){
            return comp-1;
        }
        else return -1;
        
    }
}