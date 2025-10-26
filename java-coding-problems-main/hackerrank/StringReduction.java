package hackerrank;

import java.util.Stack;

public class StringReduction {
    public static void main(String[] args) {
        String str = "zzabbaxyzt";
        reduceString(str);
//        reduceStringWithEfficientSolution(str);
    }

    private static void reduceString(String str) {
        Stack<Character> stack = new Stack<>();
        for(char c : str.toCharArray()){
            if(stack.isEmpty()){
                stack.push(c);
            }else if(c == stack.peek()){
                stack.pop();
            }else{
                stack.push(c);
            }
        }
        StringBuilder result = new StringBuilder();
        for(Character c: stack){
            result.append(c);
        }
        System.out.println(result);
    }
}
