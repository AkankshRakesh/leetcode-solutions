class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                char nextCh = (char)(s.charAt(i - 1) + (int)(ch - '0'));
                sb.append(nextCh);
            }
            else 
                sb.append(ch);
        }

        return sb.toString();
    }
}