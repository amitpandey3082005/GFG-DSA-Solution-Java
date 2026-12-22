import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean reachesOne(int n) {
        HashSet<Integer> set = new HashSet<>(); // Use HashSet instead of Set

        // Outer loop: repeat sequence until n becomes 1
        while (n != 1) {
            // If n was already seen, we are stuck in an infinite cycle
            if (set.contains(n)) {
                return false;
            }
            set.add(n); // Store the current number in the sequence

            // Inner loop: calculate sum of squares of digits of n
            int sum = 0;
            while (n != 0) {
                int lastDigit = n % 10;
                sum += lastDigit * lastDigit;
                n /= 10;
            }

            n = sum; // Replace n with the newly calculated sum
        }

        return true; // Reached 1
    }
}
