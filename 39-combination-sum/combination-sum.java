class Solution {
    public void f(int i,int n,int[] a,List<List<Integer>> ans,List<Integer> temp,int target){
        if(i==n) return;
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        f(i+1,n,a,ans,temp,target);
        if(a[i]<=target){
            temp.add(a[i]);
            f(i,n,a,ans,temp,target-a[i]);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] c, int target) {
        int n=c.length;
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        f(0,n,c,ans,temp,target);
        return ans;
    }
}