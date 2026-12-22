public final class SmokeTest {
    public static void main(String[] args) {
        int[] values={4,1,3}; Algorithms.insertionSort(values); assert Algorithms.binarySearch(values,3)==1;
        Algorithms.BoundedStack<String> stack=new Algorithms.BoundedStack<>(1); stack.push("x"); assert stack.pop().equals("x");
        Algorithms.IntQueue queue=new Algorithms.IntQueue(2); queue.enqueue(2); queue.enqueue(3); assert queue.dequeue()==2; assert queue.dequeue()==3;
    }
}
