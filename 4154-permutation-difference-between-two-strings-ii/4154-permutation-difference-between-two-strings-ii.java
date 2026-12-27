class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character, List<Integer>> map1 = new HashMap<>();
        Map<Character, List<Integer>> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map1.putIfAbsent(ch, new ArrayList<>());
            map1.get(ch).add(i);
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            map2.putIfAbsent(ch, new ArrayList<>());
            map2.get(ch).add(i);
        }

        long sum = 0;
        for(char ch : map1.keySet()){
            List<Integer> list1 = map1.get(ch);
            List<Integer> list2 = map2.get(ch);

            for(int i=0;i<list1.size();i++){
                long diff = Math.abs(list1.get(i) - list2.get(i));

                sum += diff;
            }
        }
        return sum;
    }
}