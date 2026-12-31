class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int leftP = 1;
        int rightP = 1;
        for (int i=0; i<n; i++){
            prefix[i] = leftP;
            leftP *= nums[i];
        }
        for (int j=n-1; j >=0; j--){
            suffix[j] = rightP;
            rightP *= nums[j];
        }
        for (int k=0; k < n; k++){
            answer[k] = prefix[k]*suffix[k];
        }
        return answer;
    }
}