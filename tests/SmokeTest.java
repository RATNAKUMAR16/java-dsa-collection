public final class SmokeTest {
    public static void main(String[] args) {
        int[] values={4,1,3}; Algorithms.insertionSort(values); assert Algorithms.binarySearch(values,3)==1;
        BoundedStack<String> stack=new BoundedStack<>(1); stack.push("x"); assert stack.pop().equals("x");
        IntQueue queue=new IntQueue(2); queue.enqueue(2); queue.enqueue(3); assert queue.dequeue()==2; assert queue.dequeue()==3;
    }
}
