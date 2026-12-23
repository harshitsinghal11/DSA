class Solution {
    public int[] sortArray(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int[] output = new int[nums.length];
        int index = 0;

        for (int num: nums){
            max = Math.max(num, max);
            min = Math.min(num, min);
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }
        
        for (int num = min; num <= max; num++) {
            int freq = mp.getOrDefault(num, 0);

            for (int i=0; i<freq; i++){
                output[index] = num;
                index++;
            }
                
        }
        return output;
    }
}