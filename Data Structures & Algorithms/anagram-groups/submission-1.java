class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String s:strs){
            int[] arr = new int[26];
            for(int i=0; i<s.length(); i++){
                arr[s.charAt(i)-'a']++;
            }

            String arrStr = Arrays.toString(arr);
            List<String> list = map.getOrDefault(arrStr, new ArrayList<String>());
            list.add(s);
            map.put(arrStr, list);
        }

        return new ArrayList<>(map.values());

    }
}
