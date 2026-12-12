import java.util.HashMap;
import java.util.Map;

class Solution {
    public int minSubarray(int[] nums, int p) {
        long total = 0;
        for (int x : nums) {
            total += x;
        }

        int rem = (int) (total % p);
        if (rem == 0) {
            return 0;
        }

        int n = nums.length;
        int best = n;
        Map<Integer, Integer> last = new HashMap<>();
        last.put(0, -1);

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = (sum + nums[i]) % p;
            int target = (sum - rem + p) % p; // prefix remainder we need earlier

            if (last.containsKey(target)) {
                best = Math.min(best, i - last.get(target));
            }

            last.put(sum, i); // keep the latest index to minimize removed length
        }

        return best == n ? -1 : best;
    }
}