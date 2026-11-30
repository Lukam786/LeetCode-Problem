
class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) != '*') {
                st.push(s.charAt(i));
            } else {
                st.pop();
            }
        }

        while (!st.isEmpty()) {
            char ch = st.pop();
            sb.append(ch);
        }

        return sb.reverse().toString();
    }
}
