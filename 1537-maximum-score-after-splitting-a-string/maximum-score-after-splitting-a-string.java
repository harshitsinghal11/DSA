class Solution {
    public int maxScore(String s) {
        int totalOnes = 0;
        int zero = 0;
        int ones = 0;
        int rightOnes = 0;
        int maxScore=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '1'){
                totalOnes++;
            }
        }
        for(int i=0; i<s.length()-1; i++){
            if (s.charAt(i) == '0'){
                zero++;
            } else{
                ones++;
            }
            rightOnes=totalOnes-ones;
            maxScore = Math.max(maxScore, zero + rightOnes);
        }
        return maxScore;
    }
}