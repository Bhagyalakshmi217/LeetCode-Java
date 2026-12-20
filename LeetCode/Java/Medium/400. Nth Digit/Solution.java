
class Solution {
    public int findNthDigit(int n) {

        long digit = 1;
        long count = 9;
        long start = 1;

        // Step 1: Find the digit group
        while (n > digit * count) {
            n -= digit * count;
            digit++;
            count *= 10;
            start *= 10;
        }

        // Step 2: Find the actual number
        long number = start + (n - 1) / digit;

        // Step 3: Find the index
        int index = (int)((n - 1) % digit);

        // Step 4: Extract the digit
        String s = String.valueOf(number);

        return s.charAt(index) - '0';
    }
}
