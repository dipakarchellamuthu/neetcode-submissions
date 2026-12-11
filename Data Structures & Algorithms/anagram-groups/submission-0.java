class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        for(String i:strs){
            boolean added = false;
            for(List<String> list : res){
                if(checkAnagram(list.get(0), i)){
                    list.add(i);
                    added = true;
                }
            }
            if(!added){
                List<String> temp = new ArrayList<>();
                temp.add(i);
                res.add(temp);
            }
        }

        return res;

    }
    public boolean checkAnagram(String s1, String s2){
        if(s1.length() != s2.length()) return false;

        int[] arr = new int[26];

        for(int i=0; i<s1.length(); i++){
            arr[s1.charAt(i)-97]++;
            arr[s2.charAt(i)-97]--;
        }

        for(int i=0; i<26; i++)
            if(arr[i]!=0) return false;
        return true;
    }
}
