class Max{
    int[] heap;
    int size;
    int capacity;

    public Max(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new int[capacity];
    }

    int parent(int i) {
        return (i - 1) / 2;
    }

    int leftChild(int i) {
        return 2 * i + 1;
    }

    int rightChild(int i) {
        return 2 * i + 2;
    }

    boolean isLeaf(int i) {
        return i >= (size / 2) && i < size;
    }

    void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    void insert(int element) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }
        heap[size] = element;
        int current = size;
        while (current > 0 && heap[current] > heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
        size++;
    }

    void maxHeapify(int i) {
        if (isLeaf(i)) {
            return;
        }

        int largest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < size && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            maxHeapify(largest);
        }
    }

    int extractMax() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return -1; // Or throw an exception
        }
        int popped = heap[0];
        heap[0] = heap[--size];
        maxHeapify(0);
        return popped;
    }
}

public class Maxheap {
    public static void main(String[] args) {
        Max maxHeap = new Max(10);
        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(5);
        maxHeap.insert(25);
        maxHeap.insert(15);

        System.out.println("Max-Heap elements:");
        for (int i = 0; i < maxHeap.size; i++) {
            System.out.print(maxHeap.heap[i] + " ");
        }
        System.out.println();

        System.out.println("Extracted max: " + maxHeap.extractMax());
        System.out.println("Max-Heap elements after extraction:");
        for (int i = 0; i < maxHeap.size; i++) {
            System.out.print(maxHeap.heap[i] + " ");
        }
        System.out.println();
    }

    
}
