class KthLargest {
    private PriorityQueue<Integer> maxHeap;
    private int maxSize;

    public KthLargest(int k, int[] nums) {
        maxSize = k;
        this.maxHeap = new PriorityQueue<>();
        for(int i : nums){
            maxHeap.add(i);
            if(maxHeap.size() > k) maxHeap.poll();
        }
    }
    
    public int add(int val) {
        maxHeap.add(val);
        if(maxHeap.size() > maxSize) maxHeap.poll();
        return maxHeap.peek();
    }
}
