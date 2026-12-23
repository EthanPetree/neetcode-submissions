class MedianFinder {
    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(minHeap.peek() != null && num > minHeap.peek()){
            minHeap.add(num);
        } else {
            maxHeap.add(num);
        }

        if(minHeap.size() - maxHeap.size() > 1){
            maxHeap.add(minHeap.poll());
        } else if (maxHeap.size() - minHeap.size() > 1){
            minHeap.add(maxHeap.poll());
        }
    }
    
    public double findMedian() {
        if(maxHeap.isEmpty() || minHeap.isEmpty()){
            return (maxHeap.isEmpty() ? minHeap.peek() : maxHeap.peek());
        }
        if((maxHeap.size() + minHeap.size()) % 2 == 0){
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        } else {
            return (maxHeap.size() > minHeap.size()) ? maxHeap.peek() : minHeap.peek();
        }
        
    }
}
