class Solution {
    public int digitCounter(int digit){
        int count = 0;
        while(digit != 0){
            digit = digit / 10;
            count++;
        }
        return count;
    }
    public int findNumbers(int[] nums) {
        int evenCount = 0;
        int n = nums.length;
        int[] newArr = new int[n];
        for (int i = 0; i < n; i++){
            newArr[i] = digitCounter(nums[i]);
        }
        for (int i = 0; i < n; i++){
            if ((newArr[i] % 2) == 0){
                evenCount++;
            }
        }
        return evenCount;
    }
}