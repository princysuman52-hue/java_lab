import java.util.*;

public class Main {
    static String remove(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            if (!st.isEmpty() && st.peek() == s.charAt(i)) {
                st.pop();
            } 
            else {
                st.push(s.charAt(i));
            }
        }

        String ans = "";

        for (char ch : st) {
            ans = ans + ch;
        }

        return ans;
    }

    public static void main(String[] args) {

        String s = "abbaca";

        System.out.println(remove(s));
    }
}
