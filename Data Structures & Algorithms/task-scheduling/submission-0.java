class Solution {
    public int leastInterval(char[] tasks, int n) {
        int time = 0;
        int[] tracker = new int[26];
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        ArrayDeque<Integer[]> queue = new ArrayDeque();

        for(int i = 0; i < tasks.length; i++){
            tracker[tasks[i] - 'A']++;
        }

        for(int i = 0; i < tracker.length; i++){
            if (tracker[i] > 0) maxHeap.add(tracker[i]);
        }

        while(!maxHeap.isEmpty() || !queue.isEmpty()){
            if(!queue.isEmpty() && time >= queue.peek()[1]){
                maxHeap.add(queue.remove()[0]);
            }
            if(maxHeap.isEmpty()){
                time += queue.peek()[1] - time;
                continue;
            }
            int task = maxHeap.poll();
            task--;
            if(task > 0) queue.add(new Integer[]{task, time + n + 1});
            time++;
        }

        return time;
    }
}
