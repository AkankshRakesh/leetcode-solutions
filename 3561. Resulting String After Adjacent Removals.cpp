class Solution {
public:
    bool isAdjacent(char ch1, char ch2) {
        if ((ch1 + 1 == ch2 || ch1 - 1 == ch2) ||
            (ch1 == 'a' && ch2 == 'z') ||
            (ch1 == 'z' && ch2 == 'a'))
            return true;

        return false;
    }

    string resultingString(string s) {
        int n = s.length();
        stack<char> st;

        for (int i = 0; i < n; i++) {
            if (!st.empty() && isAdjacent(st.top(), s[i]))
                st.pop();
            else
                st.push(s[i]);
        }

        string sb;
        while (!st.empty()) {
            sb += st.top();
            st.pop();
        }

        reverse(sb.begin(), sb.end());

        return sb;
    }
};   