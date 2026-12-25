class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long cnt = 0;

        for(int i=0;i<n;i++){
            if(i>0 && nums[i] == nums[i-1]){
                cnt++;
            }
            else{
                cnt = 1;
            }
            sum += cnt;
        }
        return sum;
    }
}