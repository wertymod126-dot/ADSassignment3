import java.util.Arrays;

public class Experiment{
    private Sorter sorter;
    private Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        long startTime = System.nanoTime();

        if (type.equals("Basic")) {
            sorter.bubbleSort(copy);
        } else if (type.equals("Advanced")) {
            sorter.mergeSort(copy);
        }

        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public long measureSearchTime(int[] arr, int target) {
        long startTime = System.nanoTime();
        searcher.search(arr, target);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1500};
        String[] sizeNames = {"Small (10)", "Medium (100)", "Large (1500)"};

        for (int i = 0; i < sizes.length; i++) {
            int[] randomArr = sorter.generateRandomArray(sizes[i]);
            int[] sortedArr = Arrays.copyOf(randomArr, randomArr.length);
            sorter.mergeSort(sortedArr);

            System.out.println("\nSIZE of ARRAY: " + sizes[i]);

            System.out.println("Sorting Random Array:");
            System.out.println("  Bubble Sort (Basic): " + measureSortTime(randomArr, "Basic") + " ns");
            System.out.println("  Merge Sort (Advanced): " + measureSortTime(randomArr, "Advanced") + " ns");

            System.out.println("Sorting Already Sorted Array:");
            System.out.println("  Bubble Sort (Basic): " + measureSortTime(sortedArr, "Basic") + " ns");
            System.out.println("  Merge Sort (Advanced): " + measureSortTime(sortedArr, "Advanced") + " ns");

            int target = randomArr[sizes[i] - 1];
            System.out.println("Searching for element:");
            System.out.println("  Linear Search (Random Array): " + measureSearchTime(randomArr, target) + " ns");
            System.out.println("  Linear Search (Sorted Array): " + measureSearchTime(sortedArr, target) + " ns");
        }
    }
}
