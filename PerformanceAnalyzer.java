public class PerformanceAnalyzer {

    public static long measureTime(String algo, int[] arr) {
        long start = System.nanoTime();

        switch(algo) {
            case "Bubble":
                SortAlgorithms.bubbleSort(arr);
                break;
            case "Insertion":
                SortAlgorithms.insertionSort(arr);
                break;
            case "Merge":
                SortAlgorithms.mergeSort(arr, 0, arr.length - 1);
                break;
        }

        long end = System.nanoTime();
        return (end - start) / 1000000;
    }
}