class Solution {
    private int reverseNumber(int n){
        int rev = 0;
        while(n>0){
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10; 
        }
        return rev;
    }

    public int findMirrorException(int[] nums) {
        Set <Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        for(int value : set){
            if(set.contains(reverseNumber(value))){
                continue;
            }
            return value;
        }
        return -1;
    }
}