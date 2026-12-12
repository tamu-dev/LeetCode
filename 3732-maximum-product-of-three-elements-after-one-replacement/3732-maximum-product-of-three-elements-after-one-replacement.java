class Solution {
    public long maxProduct(int[] nums) {
        int maxOne = 0;
        int maxTwo = 0;

        for(int num : nums){
            int val = Math.abs(num);

            if(val > maxOne){
                maxTwo = maxOne;
                maxOne = val;
            }else if(val > maxTwo){
                maxTwo = val;
            }
        }
        return(long) maxOne * maxTwo * 100000;
    }
}