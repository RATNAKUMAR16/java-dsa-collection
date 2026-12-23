package io.github.ratnakumar16.dsa;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DsaTest {
    @Test
    void linkedListSupportsFifoOperations() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A"); list.addLast("B"); list.addLast("C");
        assertEquals(List.of("A", "B", "C"), list.toList());
        assertEquals("A", list.removeFirst());
        assertEquals(2, list.size());
    }

    @Test
    void mergeSortAndBinarySearchWork() {
        int[] arr = {9, 3, 7, 1, 5, 2};
        DsaAlgorithms.mergeSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 5, 7, 9}, arr);
        assertEquals(3, DsaAlgorithms.binarySearch(arr, 5));
        assertEquals(-1, DsaAlgorithms.binarySearch(arr, 42));
    }
}
