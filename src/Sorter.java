public class Sorter {
    public void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    public static void mergeSort(int[] arr) {
        int length = arr.length;
        if (length <= 1) return;
        int middle = length / 2;
        int[] leftArr = new int[middle];
        int[] rightArr = new int[length - middle];
        int i =0; // left array
        int j = 0; // right array
        for (; i < length; i++) {
            if (i < middle) {
                leftArr[i] = arr[i];
            }
            else {
                rightArr[j] = arr[i];
                j++;
            }
        }
        mergeSort(leftArr);
        mergeSort(rightArr);
        merge(leftArr,rightArr,arr);

    }

    private static void merge(int[] leftArr, int[] rightArr, int[] arr) {
        int leftArrSize = arr.length/2;
        int rightArrLength = arr.length - leftArrSize;
        int i = 0; // original arr
        int l = 0;  //left arr
        int r = 0;  //right arr
        while (l < leftArrSize && r < rightArrLength) {
            if (leftArr[l] <= rightArr[r]) {
                arr[i] = leftArr[l];
                i++;
                l++;
            }
            else {
                arr[i] = rightArr[r];
                i++;
                r++;
            }
        }
        while (l < leftArrSize) {
            arr[i] = leftArr[l];
            i++;
            l++;
        }
        while (r < rightArrLength) {
            arr[i] = rightArr[r];
            i++;
            r++;
        }
    }

    public void printArray(int[] arr) {
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }

    public int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * 10000);
        }
        return arr;
    }
}
