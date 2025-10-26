package leetcode;

public class FlipsInBitAORB {
    public int minFlips(int a, int b, int c) {
        int flips = 0; // Initialize flip counter

        // Loop through each bit (0 to 31)
        for (int i = 0; i < 32; i++) {

            // Extract the i-th bit of a, b, and c
            int aBit = (a >> i) & 1; // Right-shift 'a' by 'i', then AND with 1 to get the bit
            int bBit = (b >> i) & 1; // Same for 'b'
            int cBit = (c >> i) & 1; // Same for 'c'

            // Check if the current bit in 'c' is 0 or 1
            if (cBit == 0) {
                // Case 1: c's bit is 0 → both a and b's bits must be 0
                flips += (aBit + bBit); // Flip all 1's to 0's
            } else {
                // Case 2: c's bit is 1 → at least one of a or b's bits must be 1
                if (aBit == 0 && bBit == 0) {
                    flips += 1; // Flip one of them to 1
                }
            }
        }
        return flips; // Total flips needed
    }
}
