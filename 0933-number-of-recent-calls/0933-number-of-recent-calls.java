class RecentCounter {
    Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {
        queue.add(t);

        int margin = t - 3000;

        while (!queue.isEmpty() && queue.peek() < margin) {
            queue.remove();
        }

        return queue.size();
    }
}