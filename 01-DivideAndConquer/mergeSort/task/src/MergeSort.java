public class MergeSort<T> extends Sorter<T> {
    public void sort(Comparable<T>[] arr, int left, int right) {
        throw new UnsupportedOperationException("Not Implemented");
    }

    public void sort(Comparable<T>[] arr) {
        // DO NOT TOUCH. This is an alias method.
        sort(arr, 0, arr.length - 1);
    }

    public void merge(Comparable<T>[] arr, int left, int mid, int right) {
        // Implement merging method here
    }

    public void merge(Comparable<T>[] arr, int left, int right) {
        // DO NOT TOUCH. This is an alias method.
        int size = right - left + 1;
        int mid = left + (size) / 2;
        merge(arr, left, mid, right);
    }
}