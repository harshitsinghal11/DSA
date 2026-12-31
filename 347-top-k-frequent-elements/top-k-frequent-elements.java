class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        HashMap<Integer, Integer> map = new HashMap<>();
        int highestFreq = Integer.MIN_VALUE;
        int index = 0;
        for (int num: nums){
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);
            highestFreq = Math.max(highestFreq, map.get(num));
        }
        while(index < k && highestFreq > 0){
            for (int key: map.keySet()){
                if (map.get(key) == highestFreq){
                    result[index] = key;
                    index++;
                    if (index == k) {
                        return result;
                    }
                }
            }
            highestFreq--;
            }
        return result;
    }
}