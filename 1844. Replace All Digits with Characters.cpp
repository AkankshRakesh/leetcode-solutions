class Solution {
public:
    string replaceDigits(string s) {
        string sb;

        for (int i = 0; i < s.length(); i++) {
            char ch = s[i];

            if (ch >= '0' && ch <= '9') {
                char nextCh = (char)(s[i - 1] + (int)(ch - '0'));
                sb += nextCh;
            }
            else {
                sb += ch;
            }
        }

        return sb;
    }
};