class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int actSum = 0;
        int realSum = 0;
        
        for (int num: nums){
            actSum += num;
            realSum = n*(n+1)/2;
        }
        return realSum - actSum;
    }
}