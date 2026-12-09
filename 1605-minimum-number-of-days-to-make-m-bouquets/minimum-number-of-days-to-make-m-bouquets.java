class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) return -1;

        int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        for (int d : bloomDay) {
            lo = Math.min(lo, d);
            hi = Math.max(hi, d);
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canMake(bloomDay, mid, m, k)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private boolean canMake(int[] bloomDay, int mid, int m, int k) {
        int bouquets = 0, streak = 0;
        for (int d : bloomDay) {
            if (d <= mid) {
                streak++;
                if (streak == k) {
                    bouquets++;
                    streak = 0;
                    if (bouquets == m) return true;
                }
            } else {
                streak = 0;
            }
        }
        return false;
    }
}