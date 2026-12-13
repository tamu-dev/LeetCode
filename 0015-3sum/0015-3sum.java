class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> unique = new HashSet<>();
        for(int i=0;i<n;i++){
            Set<Long> st = new HashSet<>();
            for(int j=i+1;j<n;j++){
                long third = -(long)(nums[i] + nums[j]);
                if(st.contains(third)){
                    List<Integer> triplet = new ArrayList<>(
                        Arrays.asList(nums[i],nums[j],(int)third)
                    );
                    Collections.sort(triplet);
                    unique.add(triplet);
                }
                st.add((long)nums[j]);
            }
        }
        return new ArrayList <> (unique);
    }
}