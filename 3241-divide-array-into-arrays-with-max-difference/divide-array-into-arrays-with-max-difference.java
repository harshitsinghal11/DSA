class Solution {
    public int[][] divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        
        int[][] output = new int[n/3][3];
        int first = 0; 
        int last = first+2;
        int index = 0;
        for (int i=0; i<n/3; i++){
            if(nums[last] - nums[first] <= k){
                for(int j=0; j<3; j++){
                    output[i][j] = nums[index];
                    index++;
                }
                first = last+1;
                last = first+2;
            } else{
                return new int[0][0];
            }
        }
        return output;
    }
}