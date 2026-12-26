class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0;
        int right = n-1;

        for (int i=n-1; i>=0; i--){
            if (nums[left]*nums[left] < nums[right]*nums[right]){
                result[i] = nums[right]*nums[right];
                right--;
            } else{
                result[i] = nums[left]*nums[left];
                left++;
            }
        }
        return result;
    }
}