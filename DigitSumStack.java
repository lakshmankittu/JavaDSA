import java.util.*;

public class DigitSumStack {

    public static Stack<Integer> processStack(Stack<Integer> intStack) {
        Stack<Integer> temp1 = new Stack<>(); // odd digit sum
        Queue<Integer> temp2 = new LinkedList<>(); // even digit sum

        while(!intStack.isEmpty()){
            int num = intStack.pop();
            int sum = digitSum(num);
            if (sum % 2 == 1) {
                temp1.push(num);
            } else {
                temp2.add(num);
            }
        }
        
        Stack<Integer> outStack = new Stack<>();
        // Push temp1 in reverse order
        while (!temp1.isEmpty()) {
            outStack.push(temp1.pop());
        }
        // Push temp2 in original order
       while(!temp2.isEmpty()){
            outStack.push(temp2.poll());
        }
        return outStack;
    }

    private static int digitSum(int num) {
        int sum = 0;
        num = Math.abs(num);
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    // Test
    public static void main(String[] args) {
        Stack<Integer> intStack = new Stack<>();
        intStack.addAll(Arrays.asList(34, 56, 12, 29, 81));

        Stack<Integer> result = processStack(intStack);

        System.out.println("Output Stack (Top -> Bottom):");
        while (!result.isEmpty()) {
            System.out.print(result.pop() + " ");
        }
    }
}