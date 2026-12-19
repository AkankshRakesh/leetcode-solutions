class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for(String word : words){
            if(index >= s.length()) return true;
            if(index + word.length() > s.length()) return false;

            for(int i = 0; i < word.length(); i++){
                if(s.charAt(index) != word.charAt(i)) return false;
                index++;
            }
        }

        return index == s.length();
    }
}