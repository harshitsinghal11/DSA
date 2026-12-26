class Solution {
    public int checkPower(double n1){
        if (n1 == 1.0){
            return 1;
        } else if (n1 < 1.0){
            return -1;
        }
        return checkPower(n1/2.0);
    }
    public boolean isPowerOfTwo(int n) {
        double n1 = n;
        if (checkPower(n1) == 1){
            return true;
        }
        return false;
    }
}