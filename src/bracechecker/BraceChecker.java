package bracechecker;

import java.util.Stack;

public class BraceChecker {
    private String text;
    public BraceChecker(String text){
        this.text = text;
    }
    public void check(){
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(' || c == '[' || c == '{'){
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()){
                    System.out.println("Error: unexpected closing brace at " + i);
                }else {
                    char p = stack.peek();
                    if ((p == '(' && c == ')') ||
                            (p == '[' && c == ']') ||
                            (p == '{' && c == '}')) {
                        stack.pop();
                    }else {
                        System.out.println("Error: opened" + p + "but closed" + c);
                    }
                }
            }
        }
    }
}
