class Solution {

    public String encode(List<String> strs) {
        String encoded = "";
        for(String s:strs)
            encoded += String.valueOf(s.length())+"|"+s;

        return encoded;
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        int i=0, len = 0;
        while(i<str.length()){
            if(str.charAt(i)!='|'){
                len = (len*10)+(str.charAt(i)-'0');
                i++;
            }
            else{
                decoded.add(str.substring(i+1, i+1+len));
                i = i+1+len;
                len = 0;
            }
        }

        return decoded;
    }
}
