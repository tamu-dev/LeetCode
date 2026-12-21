class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double sum = 0.0;
        for(int i=0;i<n;i++){
            int maxVal = nums[i];
            int minVal = nums[i];
            for(int j=i;j<n;j++){
                maxVal = Math.max(maxVal,nums[j]);
                minVal = Math.min(minVal,nums[j]);
                sum+= (double) maxVal / minVal;
            }
        }
        return sum;
    }
}