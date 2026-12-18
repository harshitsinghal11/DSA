class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] charArr = new int[26];

        for (int ch: chars.toCharArray()){
            charArr[ch-'a']++;
        }

        int result = 0;
        for (String word: words){
            int[] wordArr = new int[26];
            for (char ch: word.toCharArray()){
                wordArr[ch-'a']++;
            }
            boolean ok = true;
            for (int i=0; i<26; i++){
                if (wordArr[i] > charArr[i]){
                    ok = false;
                    break;
                }
            }
            if (ok == true){
                result += word.length();
            }

        }
        return result;
    }
}