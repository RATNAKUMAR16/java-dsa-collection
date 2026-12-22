import java.util.Arrays;

public final class Algorithms {
    private Algorithms() { }

    public static final class BoundedStack<T> {
        private final Object[] values; private int size;
        public BoundedStack(int capacity) { if (capacity < 1) throw new IllegalArgumentException("capacity must be positive"); values = new Object[capacity]; }
        public void push(T value) { if (size == values.length) throw new IllegalStateException("stack full"); values[size++] = value; }
        @SuppressWarnings("unchecked") public T pop() { if (size == 0) throw new IllegalStateException("stack empty"); T value=(T)values[--size]; values[size]=null; return value; }
    }

    public static final class IntQueue {
        private final int[] values; private int head, size;
        public IntQueue(int capacity) { if (capacity < 1) throw new IllegalArgumentException("capacity must be positive"); values=new int[capacity]; }
        public void enqueue(int value) { if (size == values.length) throw new IllegalStateException("queue full"); values[(head+size)%values.length]=value; size++; }
        public int dequeue() { if (size == 0) throw new IllegalStateException("queue empty"); int value=values[head]; head=(head+1)%values.length; size--; return value; }
    }

    public static void insertionSort(int[] values) {
        for(int i=1;i<values.length;i++){int value=values[i],j=i-1;while(j>=0&&values[j]>value){values[j+1]=values[j];j--;}values[j+1]=value;}
    }
    public static int binarySearch(int[] sorted, int target) {
        int low=0,high=sorted.length-1;
        while(low<=high){int mid=low+(high-low)/2;if(sorted[mid]==target)return mid;if(sorted[mid]<target)low=mid+1;else high=mid-1;}
        return -1;
    }
    public static void main(String[] args) { int[] values={5,2,4}; insertionSort(values); System.out.println(Arrays.toString(values)); }
}
