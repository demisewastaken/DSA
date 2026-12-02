class Solution {
    int size;
    public int[] sortArray(int[] nums) {
        size = 0;
        int n = nums.length;
        int[] heap = new int[n];
        for (int i = 0; i < n; i++) {
            heapify(heap, nums[i]);
        }
        for (int i = 0; i < n; i++) {
            nums[i] = delete(heap);
        }
        return nums;
    }

    public void heapify(int[] heap, int val) {
        heap[size] = val;
        int idx = size;

        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap[parent] > heap[idx]) {
                int temp = heap[parent];
                heap[parent] = heap[idx];
                heap[idx] = temp;
                idx = parent;
            } else {
                break;
            }
        }
        size++;
    }
    public int delete(int[] heap) {
        int val = heap[0];
        size--;
        heap[0] = heap[size];
        int idx = 0;
        while (true) {
            int smallest = idx;
            int left = 2*idx + 1;
            int right = 2*idx + 2;
            if (left < size && heap[left] < heap[idx]) {
                smallest = left;
            }
            if (right < size && heap[right] < heap[smallest]) {
                smallest = right;
            }
            if (smallest == idx) break;
            int temp = heap[idx];
            heap[idx] = heap[smallest];
            heap[smallest] = temp;
            idx = smallest;
        }
        return val;

    }
}