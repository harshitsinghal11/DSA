class Solution {
    public String maximumOddBinaryNumber(String s) {
        char[] ch = s.toCharArray();
        int n = s.length();
        char[] reArr = new char[n];
        
        int zeros = 0;
        int ones = 0;
        int idx = 0;
        for (char val: ch){
            if(val == '1'){
               ones++;
            }
        }
        zeros = n-ones;

        while (ones > 0){
                reArr[idx] = '1';
                ones--;
                idx++;
        }
        while (zeros > 0){
                reArr[idx] = '0';
                zeros--;
                idx++;
        }

        for (int i=n-1; i >= 0; i--){
            if (reArr[i] == '1'){
                char temp = reArr[i];
                reArr[i] = reArr[n-1];
                reArr[n-1] = temp;
                break;
            }
        }
        String str = new String(reArr);
        return str;
    }
}