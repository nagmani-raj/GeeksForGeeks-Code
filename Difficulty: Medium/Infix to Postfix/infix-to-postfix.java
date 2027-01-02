
class Solution {
    public static String infixToPostfix(String s) {

        String ans = "";
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                ans += ch;
            }

            else if (ch == '(') {
                st.push(ch);
            }

            else if (ch == ')') {

                while (!st.isEmpty() && st.peek() != '(') {
                    ans += st.pop();
                }

                st.pop();
            }

            else {

                while (!st.isEmpty() && st.peek() != '(' &&
                       (priority(st.peek()) > priority(ch) ||
                       (priority(st.peek()) == priority(ch) && ch != '^'))) {

                    ans += st.pop();
                }

                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            ans += st.pop();
        }

        return ans;
    }

    static int priority(char ch) {

        if (ch == '^') return 3;
        if (ch == '*' || ch == '/') return 2;
        if (ch == '+' || ch == '-') return 1;

        return -1;
    }
}
