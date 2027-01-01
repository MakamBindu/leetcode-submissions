
import java.util.*;

class Solution {
    public int[] getOrder(int[][] tasks) {

        int n = tasks.length;

        // Store original indices
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices by enqueue time
        Arrays.sort(indices, (a, b) ->
            Integer.compare(tasks[a][0], tasks[b][0])
        );

        // Min Heap: processing time, then original index
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            if (tasks[a][1] != tasks[b][1]) {
                return Integer.compare(tasks[a][1], tasks[b][1]);
            }
            return Integer.compare(a, b);
        });

        int[] result = new int[n];

        int i = 0;
        int k = 0;

        long time = 0;

        while (k < n) {

            // If CPU is idle, jump to next task's arrival time
            if (pq.isEmpty() && time < tasks[indices[i]][0]) {
                time = tasks[indices[i]][0];
            }

            // Add all available tasks to the heap
            while (i < n && tasks[indices[i]][0] <= time) {
                pq.offer(indices[i]);
                i++;
            }

            // Process the task with minimum processing time
            int task = pq.poll();

            result[k++] = task;

            // Update CPU time
            time += tasks[task][1];
        }

        return result;
    }
}
