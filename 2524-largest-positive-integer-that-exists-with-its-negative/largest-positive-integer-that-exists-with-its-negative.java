class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        int max = Integer.MIN_VALUE;

        for (int num: nums){
            set1.add(num);
        }

        for (int st: set1){
            if(set1.contains(-st)){
                set2.add(st);
                max = Math.max(max, st);
            }
        }
        if (set2.isEmpty()) return -1;

        return max;
    }
}