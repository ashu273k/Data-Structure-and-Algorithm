import java.util.*;

class MinHeap {
    private List<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    private int parent(int i) { return (i - 1)/2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    private void siftUp(int k) {
        
        while (k > 0 && heap.get(k) < heap.get(parent(k))) {
            swap(k, parent(k));
            k = parent(k);
        }
    }

    private void siftDown(int k) {
        int smallest = k;
        int left = leftChild(k);
        int right = rightChild(k);
        int size = heap.size();

        if (left < size && heap.get(left) < heap.get(smallest)) {
            smallest = left;
        }

        if ( right < size && heap.get(right) < heap.get(smallest)) {
            smallest = right;
        }

        if (smallest != k) {
            swap(k, smallest);
            siftDown((smallest));
        }
    }

    public void insert(int val) {
        heap.add(val);
        siftUp(heap.size() - 1);
    }

    public int extractMin() {
        if (heap.size() == 0) throw new IllegalStateException("Heap is empty");

        int min = heap.get(0);
        int lastVal = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastVal);
            siftDown(0);
        }

        return min;
    }

    public int peek() {
        if (heap.size() == 0) throw new IllegalStateException("Heap is empty");
        return heap.get(0);
    }

    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();
        minHeap.insert(10);
        minHeap.insert(5);
        minHeap.insert(30);
        minHeap.insert(2);

        System.out.println("Min: " + minHeap.extractMin()); // Should be 2
        System.out.println("Min: " + minHeap.extractMin()); // Should be 5
        System.out.println("Min: " + minHeap.extractMin()); // Should be 10
    }
}