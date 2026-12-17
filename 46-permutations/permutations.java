class Solution {
    public void f(int l,int[] a,List<List<Integer>> ans,List<Integer> temp,int[] vis){
        if(l==a.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<a.length;i++){
            if(vis[i]==1) continue;
            vis[i]=1;
            temp.add(a[i]);
            f(l+1,a,ans,temp,vis);
            temp.remove(temp.size()-1);
            vis[i]=0;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        int[] vis=new int[n];
        f(0,nums,ans,temp,vis);
        return ans;
        
    }
}