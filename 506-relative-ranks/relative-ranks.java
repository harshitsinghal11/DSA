class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        int[] org = new int[n];
        String[] result = new String[n];
        HashMap<Integer, Integer> map = new HashMap<>();

        int idx1 = 0;
        int idx2 = 0;
        int rank = 1;
        
        for (int scr: score){
            org[idx1] = scr;
            idx1++;
        }
        
        Arrays.sort(score);
        for (int i=n-1; i >= 0; i--){
            map.put(score[i], rank);
            rank++;
        }

        for (int real: org){
            if (map.get(real) == 1){
                result[idx2] = "Gold Medal";
            } else if (map.get(real) == 2){
                result[idx2] = "Silver Medal";
            } else if (map.get(real) == 3){
                result[idx2] = "Bronze Medal";
            } else{
                result[idx2] = String.valueOf(map.get(real));
            }
            idx2++;
        }
        return result;
    }
}