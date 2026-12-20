package org.hunter;

public class PowerOfTwo {

    public boolean isPowerOfTwo(int n) {
        if (n == 1) {
            return true;
        }
        long value = 2;
        while (true) {
            if (value == n) {
                return true;
            }
            if (value > n) {
                return false;
            }
            value *= 2;
        }
    }
}
