class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int posIdx = 0;
        int negIdx = posIdx+1;
        for (int i = 0; i<n; i++){
            if (nums[i] > 0){
                result[posIdx] = nums[i];
                posIdx = posIdx+2;
            } else{
                result[negIdx] = nums[i];
                negIdx = negIdx+2;
            }
        }

        return result;
    }
}