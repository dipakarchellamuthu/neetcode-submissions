class Solution {
    public boolean isAnagram(String s, String t) {
        int slen = s.length();
        int tlen = t.length();

        if(slen != tlen) 
            return false;
        
        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for(int i=0; i<s.length(); i++){
            arr1[s.charAt(i)-97]++;
            arr2[t.charAt(i)-97]++;
        }

        if(!Arrays.equals(arr1, arr2))
            return false;

        return true;
    }
}
