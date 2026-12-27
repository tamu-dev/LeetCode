class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int n = x;
        if(x < 70){
            int required = 70 - x;
            int timeNeeded = required * fastRate;

            if(timeNeeded > t){
                return x + t / fastRate;
            }
                n = 70; 
                t -= timeNeeded;
        }
        int div = t / slowRate;
        n += div;
        return Math.min(n,100);
    }
}