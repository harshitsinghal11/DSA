class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[52];
        int length = 0;
        boolean hasOdd = false;

        for (char ch: s.toCharArray()){
            if (ch >= 'a' && ch <= 'z'){
                freq[ch-'a']++;
            } else{
                freq[ch-'A' + 26]++;
            }
        }
        
        for (int i=0; i<52; i++){
            if ((freq[i] % 2) == 0){
                length += freq[i];
            } else{
                length += freq[i] - 1;
                hasOdd = true;
            }
        }
        if (hasOdd == true){
            length += 1;
        }
        return length;
    }
}