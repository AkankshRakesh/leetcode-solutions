class Solution {
    public boolean isAdjacent(char ch1, char ch2){
        if((ch1 + 1 == ch2 || ch1 - 1 == ch2) || (ch1 == 'a' && ch2 == 'z') || (ch1 == 'z' && ch2 == 'a')) 
            return true;

        return false;
    }
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
   
        for(int i = 0; i < n; i++){
            if(!st.isEmpty() && isAdjacent(st.peek(), s.charAt(i))) st.pop();
            else st.push(s.charAt(i));
        }
        
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}