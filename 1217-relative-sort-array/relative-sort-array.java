class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] output = new int[n1];
        int index = 0;
        Arrays.sort(arr1);
        HashMap<Integer, Integer> mp1 = new HashMap<>();

        for (int val: arr1){
            mp1.put(val, mp1.getOrDefault(val, 0) + 1);
        }

        for (int num: arr2){
            int freq = mp1.get(num);
            for (int i=0; i<freq; i++){
                output[index] = num;
                index++;
            }
            mp1.remove(num);
        }

        for (int num: arr1){
            if (mp1.containsKey(num)){
                output[index] = num;
                index++;
        }

        }
        return output;
    }
}