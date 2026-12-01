class Solution {
    int size = 0;
    public int lastStoneWeight(int[] stones) {
        int[] heap = new int[stones.length];
        for (int i = 0; i < stones.length; i++) {
            heapifyUp(heap, stones[i]);
        }

        while (size > 1) {
            int y = delete(heap);
            int x = delete(heap);
            if (x != y) {
                heapifyUp(heap, y - x);
            }
        }
        if (size == 0) return 0;
        return heap[0];


    }
    public int delete(int[] heap) {
        int val = heap[0];
        heap[0] = heap[size-1];
        size--;
        int idx = 0;
        while (true) {
            int left = 2*idx + 1;
            int right = 2*idx + 2;
            int largest = idx;
            if (left < size && heap[left] > heap[largest]) {
                largest = left;
            }
            if (right < size && heap[right] > heap[largest]) {
                largest = right;
            }
            if (largest == idx) break;

            int temp = heap[largest];
            heap[largest] = heap[idx];
            heap[idx] = temp;
            idx = largest;
        }
        return val;
    }

    public void heapifyUp(int[] heap, int val) {
        heap[size] = val;
        int idx = size;
    
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (val > heap[parent]) {
                int temp = heap[parent];
                heap[parent] = val;
                heap[idx] = temp;
                idx = parent;
            } else {
                break;
            }
        }
        size++;
    }
}