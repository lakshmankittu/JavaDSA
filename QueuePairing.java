import java.util.*;

public class QueuePairing {

    public static Queue<String> pairQueues(Queue<String> q1, Queue<String> q2) {
        Queue<String> outQueue = new LinkedList<>();

        while (!(q1.isEmpty() || q2.isEmpty())) {
            String s1 = q1.poll();
            String s2 = q2.poll();

            String product1 = s1.split(":")[0];
            String product2 = s2.split(":")[0];

            if (product1.compareTo(product2) <= 0) {
                outQueue.add(product1 + "-" + product2);
            } else {
                outQueue.add(product2 + "-" + product1);
            }
        }

        return outQueue;
    }


    public static void main(String[] args) {
        Queue<String> q1 = new LinkedList<>();
        q1.add("Laptop:Electronics");
        q1.add("Apple:Fruit");
        q1.add("Shampoo:Toiletry");

        Queue<String> q2 = new LinkedList<>();
        q2.add("Tablet:Electronics");
        q2.add("Banana:Fruit");
        q2.add("Soap:Toiletry");

        Queue<String> result = pairQueues(q1, q2);

        System.out.println("Output Queue (Front -> Rear):");
        for (String s : result) {
            System.out.print(s + " ");
        }
    }
}