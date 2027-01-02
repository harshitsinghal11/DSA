class Solution {
    public int secondHighest(String s) {
        String str = s;
        String digits = str.replaceAll("[^0-9]", "");
        char[] ch = digits.toCharArray();
        int[] nums = new int[ch.length];
        int max1 = Integer.MIN_VALUE;
        HashSet<Integer> set = new HashSet<>();

        for (int i=0; i<ch.length; i++){
            nums[i] = ch[i] -'0';
            max1 = Math.max(nums[i], max1);
            set.add(nums[i]);
        }
        if (set.size() < 2) return -1;
        for (int i = 1; max1 - i >= 0; i++){
            if (set.contains(max1-i)){
                return max1-i;
            }
        }
        return -1;
    }
}