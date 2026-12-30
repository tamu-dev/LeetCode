class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int cnt = 0;

        for(int i = 0; i < n; i++){
            int freq = 0;

            for(int j = 0; j < n; j++){
                if(arr[i].equals(arr[j])){
                    freq++;
                }
            }

            if(freq == 1){
                cnt++;

                if(cnt == k){
                    return arr[i];
                }
            }
        }

        return "";
    }
}