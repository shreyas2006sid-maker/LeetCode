
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int t = 0;

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < tickets.length; i++) {
            q.offer(i);
        }

        while (!q.isEmpty()) {
            int p = q.poll();

            tickets[p]--;
            t++;

            if (p == k && tickets[p] == 0) {
                return t;
            }

            if (tickets[p] > 0) {
                q.offer(p);
            }
        }

        return t;
    }
}
