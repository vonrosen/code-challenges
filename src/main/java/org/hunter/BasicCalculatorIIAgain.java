package org.hunter;

import java.util.Set;
import java.util.Stack;

public class BasicCalculatorIIAgain {

    public static void main(String [] args) {
        /**
         * Input: s = "3+2*2"
         * Output: 7
         * Example 2:
         *
         * Input: s = " 3/2 "
         * Output: 1
         * Example 3:
         *
         * Input: s = " 3+5 / 2 "
         */
        BasicCalculatorIIAgain b = new BasicCalculatorIIAgain();
        System.out.println(b.calculate("0-2147483647"));
        System.out.println(b.calculate("3+2*2"));
        System.out.println(b.calculate("3/2"));
        System.out.println(b.calculate("3+5 / 2 "));
    }

    /**
     * System.out.println(b.calculate("3+2*2"));
     * 4 + 6 * 2 + 10 = 26
     * @param s
     * @return
     *
     * key insight:
     * defer updating ans for * or / until last op is + or -
     */
    public int calculate(String s) {
        Set<Character> ops = Set.of('+', '-', '/', '*');
        char lastOp = '+';
        int lastValue = 0;
        int lastLastValue = 0;
        int ans = 0;
        s = s.trim();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (i == s.length() - 1) {
                lastValue = lastValue * 10 + (c - '0');
            }
            if (ops.contains(c) || i == s.length() - 1) {
                if (lastOp == '*') {
                    lastValue = lastValue * lastLastValue;
                }else if (lastOp == '/') {
                    lastValue = lastLastValue / lastValue;
                } else if (lastOp == '-') {
                    lastValue = -lastValue;
                }
                if (c == '+' || c == '-') {
                    ans += lastValue;
                    lastValue = 0;
                    lastLastValue = 0;
                } else if (c == '/' || c == '*') {
                    lastLastValue = lastValue;
                    lastValue = 0;
                } else {
                    ans += lastValue;
                }
                lastOp = c;
            } else {
                lastValue = lastValue * 10 + (c - '0');
            }
        }
        return ans;
    }

    /**
     * 4 + 6 * 2 + 10 = 26
     * @param s
     * @return
     */
    public int calculate2(String s) {
        Set<Character> ops = Set.of('+', '-', '/', '*');
        Stack<Integer> stack = new Stack<>();
        char lastOp = '+';
        StringBuilder lastValue = new StringBuilder();
        stack.push(0);
        s = s.trim();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (i == s.length() - 1) {
                lastValue.append(c);
            }
            if (ops.contains(c) || i == s.length() - 1) {
                stack.push(Integer.valueOf(lastValue.toString()));
                if (lastOp == '-') {
                    stack.push(-stack.pop());
                }else if (lastOp == '/') {
                    int value1 = stack.pop();
                    int value2 = stack.pop();
                    stack.push(value2 / value1);
                } else if (lastOp == '*') {
                    int value1 = stack.pop();
                    int value2 = stack.pop();
                    stack.push(value1 * value2);
                }
                lastValue = new StringBuilder();
                lastOp = c;
            } else {
                lastValue.append(c);
            }
        }
        int ans = 0;
        for (int value : stack) {
            ans += value;
        }
        return ans;
    }
}
