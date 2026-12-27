class Solution {
    public boolean isIsomorphic(String s, String t) {
       HashMap<Character, Integer> map1 = new HashMap<>();
       HashMap<Character, Integer> map2 = new HashMap<>();
       
       List<Integer> list1 = new ArrayList<>();
       List<Integer> list2 = new ArrayList<>();

       for (char ch1: s.toCharArray()){
        map1.putIfAbsent(ch1, map1.size()); 
        list1.add(map1.get(ch1));

       }
       for (char ch2: t.toCharArray()){
        map2.putIfAbsent(ch2, map2.size());
        list2.add(map2.get(ch2));
       }

       if(list1.equals(list2)){
        return true;
       } else{
        return false;
       }
    }
}