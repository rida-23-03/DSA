class Solution {
    public void f(int i,int[] nums,List<List<Integer>> ans,List<Integer> temp){
        if(i==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        f(i+1,nums,ans,temp);
        temp.add(nums[i]);
        f(i+1,nums,ans,temp);
        temp.remove(temp.size()-1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        f(0,nums,ans,temp);
        return ans;
        
    }
}