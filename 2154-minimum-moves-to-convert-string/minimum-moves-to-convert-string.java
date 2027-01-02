class Solution {
    public int minimumMoves(String s) {
        int i = 0;
        int n = s.length();
        int opr = 0;

        while (i < n) {
            if (s.charAt(i) == 'X') {
                opr++;
                i += 3;
            } else {
                i++;
            }
        }
        return opr;
    }
}
