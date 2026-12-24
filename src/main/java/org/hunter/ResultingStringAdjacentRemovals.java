package org.hunter;

import java.util.Stack;

public class ResultingStringAdjacentRemovals {

    public static void main(String [] args) {
        ResultingStringAdjacentRemovals r = new ResultingStringAdjacentRemovals();
        System.out.println(r.resultingString("abc"));
        System.out.println(r.resultingString("adcb"));
        System.out.println(r.resultingString("zadb"));
    }

//    public String resultingString2(String s) {
//        StringBuilder sb = new StringBuilder(s);
//        for (int i = 0; i < sb.length(); ++i) {
//            if (i == sb.length() - 1) {
//                return sb.toString();
//            }
//            if (sb.isEmpty()) {
//                return sb.toString();
//            }
//            if (isAdjacent(sb, i)) {
//                sb.delete(i, i + 2);
//                i -= 2;
//                i = Math.max(-1, i);
//            }
//        }
//        return sb.toString();
//    }

    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); ++i) {
            if (!stack.isEmpty() && isAdjacent(stack.peek(), s.charAt(i))) {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Character c : stack) {
            sb.append(c);
        }
        return sb.toString();
    }

    private boolean isAdjacent(char c1, char c2) {
        if (Math.abs(c2 - c1) == 1) {
            return true;
        }
        if (c1 == 'a' && c2 == 'z') {
            return true;
        }
        if (c2 == 'a' && c1 == 'z') {
            return true;
        }
        return false;
    }

}
