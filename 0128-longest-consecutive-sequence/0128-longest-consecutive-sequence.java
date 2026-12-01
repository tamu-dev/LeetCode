class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            values.add(nums[i]);
        }

        int longLen = 0;

        for(int value : values){
            if(values.contains(value-1)){
                continue;
            }

            int currLen = 1;
            int nextValue = value + 1;
            while(values.contains(nextValue)){
                currLen++;
                nextValue++;
            }

            longLen = Math.max(longLen, currLen);
        }
        return longLen;
    }
}