class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();
        HashSet<Character>[] reps = new HashSet[256];
        for(int i = 0; i < 256; i++) reps[i] = new HashSet<>();
        for(char[] map : mappings){
            reps[map[0]].add(map[1]);
        }

        for(int i = 0; i <= s.length() - n; i++){
            boolean poss = true;
            for(int j = i; j < i + n; j++){
                int index = j - i;
                // System.out.print(s.charAt(j) + "(" + j + ")");
                if(s.charAt(j) != sub.charAt(index) && !reps[sub.charAt(index)].contains(s.charAt(j))){
                    poss = false;
                    // System.out.print(s.charAt(i) + " " + i);
                    break;
                }
            }
            System.out.println();
            if(poss) return true;
        }

        return false;
    }
}