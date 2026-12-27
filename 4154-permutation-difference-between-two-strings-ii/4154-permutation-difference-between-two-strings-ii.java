class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        List <Integer>[] listOne = new ArrayList[26];
        List <Integer>[] listTwo = new ArrayList[26];
        for(int c=0;c<26;c++){
            listOne[c] = new ArrayList<>();
            listTwo[c] = new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            listOne[s.charAt(i)-'a'].add(i);
            listTwo[t.charAt(i)-'a'].add(i);
        }

        long ans = 0;
        for(int c=0;c<26;c++){
            for(int k=0;k<listOne[c].size();k++){
                ans += Math.abs(listOne[c].get(k) - listTwo[c].get(k));
            }
        }
        return ans;
    }
}