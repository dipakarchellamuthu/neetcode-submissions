class Solution {
    public boolean isAnagram(String s, String t) {
        int slen = s.length();
        int tlen = t.length();

        if(slen != tlen) 
            return false;
        
        int[] arr = new int[26];

        for(int i=0; i<slen; i++){
            arr[s.charAt(i)-97]++;
            arr[t.charAt(i)-97]--;
        }

        for(int i=0; i<26; i++)
            if(arr[i]!=0)
                return false;

        return true;
    }
}
