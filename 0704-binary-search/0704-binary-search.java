class Solution {
    public int searchX(int[] nums, int target, int s, int e){
        if(s>e) return -1;

        int mid = s+(e-s)/2;
        if(nums[mid] == target)   return mid;

        if(nums[mid] > target){
            return searchX(nums,target,s,mid-1);
        }
        return searchX(nums,target,mid +1,e);
    }
    public int search(int[] nums, int target) {
        return searchX(nums,target,0,nums.length-1);
    }
}