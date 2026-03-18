import java.util.*;

public class BubbleSort {

    public static Queue<String> sortQueue(Queue<String> inStrQueue) {

        // Step 1: Convert Queue to Array
        int n = inStrQueue.size();
        String[] list = new String[n];
        
         for(int i=0;i<n;i++){
            list[i]= inStrQueue.poll();
         }

        // Step 2: Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                String s1 = list[j];
                String s2 = list[j + 1];

                // Parse first element
                String name1 = s1.split(":")[0];
                int rank1 = Integer.parseInt(s1.split(":")[1]);

                // Parse second element
                String name2 = s2.split(":")[0];
                int rank2 = Integer.parseInt(s2.split(":")[1]);

                // Sorting condition
                if (rank1 > rank2 || 
                   (rank1 == rank2 && name1.compareTo(name2) > 0)) {

                    // Swap
                    list[j]= s2;
                    list[j + 1]= s1;
                }
            }
        }

        // Step 3: Convert back to Queue
        Queue<String> outStrQueue = new LinkedList<>();
        for(String s : list) {
            outStrQueue.add(s);
        }

        return outStrQueue;
    }

    // Main method for testing
    public static void main(String[] args) {
        Queue<String> inStrQueue = new LinkedList<>();
        inStrQueue.add("John:3");
        inStrQueue.add("Alice:2");
        inStrQueue.add("Bob:2");
        inStrQueue.add("Eve:1");

        Queue<String> result = sortQueue(inStrQueue);

        System.out.println("Output Queue (Front -> Rear):");
        for (String s : result) {
            System.out.print(s + " ");
        }
    }
}