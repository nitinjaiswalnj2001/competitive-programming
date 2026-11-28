
class SeatManager {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int next = 1;

    public SeatManager(int n) {
    }

    public int reserve() {
        if (!pq.isEmpty()) {
            return pq.poll();
        }

        return next++;
    }

    public void unreserve(int seatNumber) {
        pq.offer(seatNumber);
    }
}
