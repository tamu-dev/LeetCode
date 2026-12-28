class Solution {
    public boolean checkEvenCount(int num){
        int cnt  = 0;
        while(num > 0){
            num = num /10;
            cnt++;
        }
        return cnt % 2 == 0; 
    }
    public int recursive(int [] nums , int cnt, int i){
        if(i == nums.length)  return cnt;
        if(checkEvenCount(nums[i])) cnt++;
        return recursive(nums,cnt,i+1);
    }
    public int findNumbers(int[] nums) {
        return recursive(nums,0,0);
    }
}