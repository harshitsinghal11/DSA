class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int maxFreq = freq[0];
        int maxTimes = 0;
        int result = 0;

        for (int num: nums){
            freq[num]++;
            if(freq[num] > maxFreq){
                maxFreq = freq[num];
                maxTimes = 1;
            }else if (freq[num] == maxFreq) {
                maxTimes++;
            }
           
        }
        result = maxFreq * maxTimes;
        return result;
    }
}