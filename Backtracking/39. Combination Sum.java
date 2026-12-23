/*
it is necessary to add that if(target<0) we have to return bcz we are taking multiple copies of the same element.
Here there are no duplicate elements in the array so we don't have to worry about getting same list in the ans.
*/


class Solution {
    private void helper(int i,int cand[],int target,List<Integer> ls,List<List<Integer>> ans) {
        if(target<0)
        return;
        if(i>=cand.length) {
            if(target==0)
            ans.add(new ArrayList(ls));
            return;
        }
        ls.add(cand[i]);
        helper(i,cand,target-cand[i],ls,ans);
        ls.remove(ls.size()-1);
        helper(i+1,cand,target,ls,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> ls = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        helper(0,candidates,target,ls,ans);
        return ans;
    }
}
