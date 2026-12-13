class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        comb(nums,t,0,new ArrayList<>(),ans);
        return ans;
    }
    void comb(int[] nums, int t, int i , List<Integer> l, List<List<Integer>> ans){
        if(t==0){
            ans.add(new ArrayList<>(l));
            return;
        }
        if(i>=nums.length || t<0) return;

        l.add(nums[i]);
        comb(nums,t-nums[i],i,l,ans);
        l.remove(l.size()-1);
        comb(nums,t,i+1,l,ans);
    }
}
