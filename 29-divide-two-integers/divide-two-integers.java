class Solution {
    public int divide(int dividend, int divisor) {
        // 1. Handle the only 32-bit overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        // 2. Correct shortcut for divisor == 1 or -1
        if (divisor == 1) return dividend;
        if (divisor == -1) return -dividend;

        boolean neg = (dividend < 0) ^ (divisor < 0);

        // 3. Work with negative numbers to avoid Integer.MIN_VALUE overflow
        int dvd = dividend > 0 ? -dividend : dividend;
        int dvs = divisor > 0 ? -divisor : divisor;
        int count = 0;

        // 4. Double dvs with bit shifting to avoid TLE
        while (dvd <= dvs) {
            int temp = dvs;
            int multiple = 1;
            while (temp >= (Integer.MIN_VALUE >> 1) && dvd <= (temp << 1)) {
                temp <<= 1;
                multiple <<= 1;
            }
            dvd -= temp;
            count += multiple;
        }

        return neg ? -count : count;
    }
}