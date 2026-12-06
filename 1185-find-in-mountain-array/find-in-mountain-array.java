
class Solution {
    public int findInMountainArray(int target, MountainArray m) {
        int n = m.length();

        // Step 1: Find peak
        int l = 0;
        int r = n - 1;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (m.get(mid) < m.get(mid + 1)) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        int peak = l;

        // Step 2: Search in ascending part
        int idx = search(m, target, 0, peak, true);

        if (idx != -1) {
            return idx;
        }

        // Step 3: Search in descending part
        return search(m, target, peak + 1, n - 1, false);
    }

    private int search(MountainArray m, int target,
                       int l, int r, boolean asc) {

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int val = m.get(mid);

            if (val == target) {
                return mid;
            }

            if (asc) {
                if (val < target) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            } else {
                if (val < target) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
        }

        return -1;
    }
}
