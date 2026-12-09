class Solution {
public:
    bool matchReplacement(string s, string sub, vector<vector<char>>& mappings) {
        int n = sub.length();
        unordered_set<char> reps[256];

        for (int i = 0; i < 256; i++)
            reps[i] = unordered_set<char>();

        for (auto& map : mappings) {
            reps[map[0]].insert(map[1]);
        }

        for (int i = 0; i <= s.length() - n; i++) {
            bool poss = true;

            for (int j = i; j < i + n; j++) {
                int index = j - i;

                if (s[j] != sub[index] && !reps[sub[index]].count(s[j])) {
                    poss = false;
                    break;
                }
            }

            cout << endl;

            if (poss) return true;
        }

        return false;
    }
};