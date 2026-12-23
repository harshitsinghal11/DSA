class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        int start = 0;
        int end = n-1;
        char temp = '0'; 
        
        while(start <= end){
            temp = s[end];
            s[end] = s[start];
            s[start] = temp;
            start++;
            end--;
        }
    }
}