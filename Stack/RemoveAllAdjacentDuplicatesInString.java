class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && ch == st.peek()){
                st.pop();
                continue;
            }
            st.push(ch);
        }
        StringBuilder ans = new StringBuilder();
        int n = st.size();
        for(int i=0;i<n;i++){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}

//1047. Remove All Adjacent Duplicates In String

//link :- https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/description/