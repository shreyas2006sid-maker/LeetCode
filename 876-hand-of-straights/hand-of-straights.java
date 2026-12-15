import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int card : hand) {
            map.merge(card, 1, Integer::sum);
        }

        while (!map.isEmpty()) {
            int start = map.firstKey();
            int count = map.get(start);

            for (int i = start; i < start + groupSize; i++) {
                Integer freq = map.get(i);
                if (freq == null || freq < count) {
                    return false;
                }

                if (freq == count) {
                    map.remove(i);
                } else {
                    map.put(i, freq - count);
                }
            }
        }

        return true;
    }
}