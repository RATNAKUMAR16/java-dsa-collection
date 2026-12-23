package io.github.ratnakumar16.dsa;

public final class DsaAlgorithms {
    private DsaAlgorithms() { }

    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        mergeSort(arr, new int[arr.length], 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int[] buf, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, buf, left, mid);
        mergeSort(arr, buf, mid + 1, right);
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) buf[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];
        while (i <= mid) buf[k++] = arr[i++];
        while (j <= right) buf[k++] = arr[j++];
        System.arraycopy(buf, left, arr, left, right - left + 1);
    }

    public static int binarySearch(int[] sorted, int target) {
        int lo = 0, hi = sorted.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] == target) return mid;
            if (sorted[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
