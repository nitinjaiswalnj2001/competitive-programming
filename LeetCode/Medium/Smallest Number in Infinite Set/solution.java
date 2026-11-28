
class SmallestInfiniteSet {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    HashSet<Integer> set = new HashSet<>();
    int next = 1;

    public SmallestInfiniteSet() {
    }

    public int popSmallest() {
        if (!pq.isEmpty()) {
            int num = pq.poll();
            set.remove(num);
            return num;
        }

        return next++;
    }

    public void addBack(int num) {
        if (num < next && !set.contains(num)) {
            pq.offer(num);
            set.add(num);
        }
    }
}
