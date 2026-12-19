class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = n;
        int maxP = 0;
        int count = 2;
        while (count >= 0){
            maxP = (nums[i-1]-1)*(nums[i-1-1]-1);
            count--;
        }
        return maxP;
    }
}