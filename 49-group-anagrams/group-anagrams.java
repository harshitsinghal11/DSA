class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> mp = new HashMap<>();

        for (String str : strs) {
            int[] freq = new int[26];

            for (char ch : str.toCharArray()) {
                freq[ch - 'a']++;
            }

            String key = Arrays.toString(freq);

            if (mp.containsKey(key)) {
                mp.get(key).add(str);
            } else {
                List<String> group = new ArrayList<>();
                group.add(str);
                mp.put(key, group);
            }
        }

        return new ArrayList<>(mp.values());
    }
}