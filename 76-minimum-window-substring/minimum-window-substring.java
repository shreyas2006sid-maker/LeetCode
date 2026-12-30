import java.util.HashMap;

class Solution {
    public String minWindow(String s, String t) {

        if (t.length() == 0 || s.length() < t.length()) {
            return "";
        }

        HashMap<Character, Integer> h1 = new HashMap<>();
        HashMap<Character, Integer> h2 = new HashMap<>();

        int start = 0;
        int low = 0;
        int res = Integer.MAX_VALUE;

        // Store character frequencies of t
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            h1.put(c, h1.getOrDefault(c, 0) + 1);
        }

        int required = h1.size();
        int formed = 0;

        // Expand the window using the right pointer
        for (int high = 0; high < s.length(); high++) {

            char ch = s.charAt(high);
            h2.put(ch, h2.getOrDefault(ch, 0) + 1);

            // Check whether the required frequency is satisfied
            if (h1.containsKey(ch) &&
                h1.get(ch).intValue() == h2.get(ch).intValue()) {
                formed++;
            }

            // Shrink the window while it remains valid
            while (formed == required) {

                int winLen = high - low + 1;

                // Update the minimum window
                if (winLen < res) {
                    res = winLen;
                    start = low;
                }

                // Remove the leftmost character
                char leftChar = s.charAt(low);
                h2.put(leftChar, h2.get(leftChar) - 1);

                // Check whether removing it makes the window invalid
                if (h1.containsKey(leftChar) &&
                    h2.get(leftChar) < h1.get(leftChar)) {
                    formed--;
                }

                low++;
            }
        }

        // Return the smallest valid substring
        return res == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + res);
    }
}