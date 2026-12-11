class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // Math.sqrt(Math.pow(0 - arr[0],2) + Math.pow(0 - arr[1] ,2))
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0] * b[0] + b[1] * b[1], a[0] * a[0] + a[1] * a[1]));

        for(int[] arr : points){
            maxHeap.add(arr);
            if(maxHeap.size() > k) maxHeap.poll();
        }

        int size = maxHeap.size();
        int[][] result = new int[size][];
        for(int i = 0; i < size; i++){
            result[i] = maxHeap.poll();
        }

        return result;
    }
}
