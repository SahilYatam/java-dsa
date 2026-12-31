// 20. Valid Parentheses

package Stack.medium;

import java.util.*;

class IsValid {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        
        Map<Character, Character> map = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
        );

        for(char ch : s.toCharArray()){
            if(map.containsKey(ch)){
                if(stack.size() == 0){
                    return false;
                }

                char top = stack.pop();
                char topVal = map.get(ch);
                if (top != topVal) {
                    return false;
                }

            } else {
                stack.push(ch);

            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String s = "()[]{}";
        IsValid iv = new IsValid();
        boolean ans = iv.isValid(s);

        System.out.println(ans);
    }
}
