class Solution {
public:
    int firstMatchingIndex(string s) {
        for(int i = 0; i * 2 <= s.length(); i++){
            if(s[i] == s[s.length() - i - 1]) return i;
        }

        return -1;
    }
};  