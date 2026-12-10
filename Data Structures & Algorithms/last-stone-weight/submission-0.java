class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : stones){
            maxHeap.add(i);
        }

        while(maxHeap.size() > 1){
            Integer rock1 = maxHeap.poll();
            Integer rock2 = maxHeap.poll();

            if(rock1 < rock2){
                rock2 -= rock1;
                maxHeap.add(rock2);
            } else if (rock2 < rock1){
                rock1 -= rock2;
                maxHeap.add(rock1);
            }
        }

        return (maxHeap.size() > 0) ? maxHeap.peek() : 0;
    }
}
