class Solution {
    ArrayList<Integer> ans ;
    public void findIndexes(int[] nums,int target,int i){
        if(i == nums.length){
            return;
        }
        if(nums[i] == target)   ans.add(i);
        findIndexes(nums,target,i+1);
    }
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        ans = new ArrayList<>();
        
        findIndexes(nums,target,0);

        return ans;
    }
}