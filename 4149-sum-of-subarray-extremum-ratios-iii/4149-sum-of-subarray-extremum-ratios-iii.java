class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int cnt = 1;

        for(int i=1;i<n;i++){
            if(nums[i] == nums[i-1]){
                cnt++;
            }
            else{
                sum +=(long) cnt*(cnt+1)/2;
                cnt = 1;
            }
        }
        sum += (long) cnt*(cnt+1)/2;
        return sum;
    }
}