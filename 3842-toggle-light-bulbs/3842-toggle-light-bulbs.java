class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> visited = new HashSet<>();
        for(int num : bulbs){
            if(!visited.add(num)){
                visited.remove(num);
            }
        }
        List<Integer> ans = new ArrayList(visited);
        Collections.sort(ans);
        return ans;
    }
}