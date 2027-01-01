class Solution {
    public void findSubarray(int [] nums, int target, int i,List<List<Integer>>ans, List <Integer> ds){
        int n = nums.length;
        if(i == n){
            if(target == 0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if(nums[i] <= target){
            ds.add(nums[i]);
            findSubarray(nums,target-nums[i],i,ans,ds);
            ds.remove(ds.size()-1);
        }
        findSubarray(nums,target,i+1,ans,ds);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans = new ArrayList<>();
        findSubarray(candidates,target,0,ans,new ArrayList<>());
        return ans;
    }
}