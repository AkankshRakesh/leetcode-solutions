class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        int index = 0;
        for(string word : words){
            if(index >= s.length()) return true;
            if(index + word.length() > s.length()) return false;

            for(int i = 0; i < word.length(); i++){
                if(s[index] != word[i]) return false;
                index++;
            }
        }

        return index == s.length();
    }
};