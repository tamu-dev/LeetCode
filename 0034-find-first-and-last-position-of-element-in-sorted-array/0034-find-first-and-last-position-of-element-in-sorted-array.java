class Solution {
    public int lowerBound(int [] arr, int x , int n){
        int low = 0;
        int high = n-1;
        int ans = n;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] >= x){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid +1;
            }
        }
        return ans;
    }
    public int upperBound(int [] arr, int x , int n){
        int low = 0;
        int high = n-1;
        int ans = n;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] > x){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid +1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int lb = lowerBound(nums,target,n);
        int ub = upperBound(nums,target,n);
        if(lb == n || nums[lb] != target)   return new int[] {-1,-1};
        return new int[] {lb,ub-1};
    }
}