class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        int n1 = nums1.length;
        int n2 = nums2.length;
        int index = 0;
        int smallLen = Math.min(n1, n2);
        int[] result = new int[smallLen];

        for (int num1: nums1){
            set1.add(num1);
        }
        for (int num2: nums2){
            set2.add(num2);
        }
        for (int val: set1){
            if(set2.contains(val)){
                result[index] = val;
                index++;
            }
        }
        return Arrays.copyOf(result, index); 
    }
}