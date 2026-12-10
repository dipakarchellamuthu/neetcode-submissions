class Solution {
    public String longestCommonPrefix(String[] strs) {
        String res = "";
        for(int i=0; i<strs[0].length(); i++){
            char ch = '-';
            for(int j=0; j<strs.length; j++){
                if(i>=strs[j].length() || (ch!='-' && strs[j].charAt(i)!=ch))
                    return res;
                else if(ch=='-') ch = strs[j].charAt(i);
            }
            if(ch!='-') res += String.valueOf(ch);
        }

        return res;
    }
}