class Solution {
    public int countPaths(int n, int[][] roads) {
        int MOD = 1_000_000_007;
        List<List<long[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x:roads){
            int u=x[0];
            int v=x[1];
            int wt=x[2];
            adj.get(u).add(new long[]{v,wt});
            adj.get(v).add(new long[]{u,wt});
        }
        long[] dis=new long[n];
        Arrays.fill(dis,Long.MAX_VALUE);
        dis[0]=0;

        long[] ways=new long[n];
        ways[0]=1;
        PriorityQueue<long[]> pq=new PriorityQueue<>(
            (a,b)-> Long.compare(a[1],b[1])
        );
        pq.add(new long[]{0,0});

        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long cost=curr[1];

            if(cost>dis[node]) continue;
            for(long[] x:adj.get(node)){
                int v=(int)x[0];
                long wt=x[1];

                if(wt+cost<dis[v]){
                    dis[v]=wt+cost;
                    ways[v]=ways[node];
                    pq.add(new long[]{v,dis[v]});
                }
                else if(wt+cost==dis[v]){
                    ways[v]=(ways[v]+ways[node])%1000000007;
                }
            }
        }
        return (int) ways[n-1];
    }
}