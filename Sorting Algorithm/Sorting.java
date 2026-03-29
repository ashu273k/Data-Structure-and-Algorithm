

public class Sorting {

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        // bubbleSort(arr);
        selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void bubbleSort(int[] nums) {
        int n = nums.length -1;
        boolean isSorted = false;
        while (!isSorted) {
            
            isSorted = true;

            for (int i = 0; i < n; i++) {
                if (nums[i] > nums[i+1]) {
                    int temp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i+1] = temp;
                    isSorted = false;
                }
            }
            n--;
        }
    }

    public static void selectionSort(int[] nums) {

        for (int i = 0; i < nums.length -1; i++) {

            int lowestNumberIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[lowestNumberIndex]) {
                    lowestNumberIndex = j;
                }
            }

            if (lowestNumberIndex != i) {
                int temp = nums[i];
                nums[i] = nums[lowestNumberIndex];
                nums[lowestNumberIndex] = temp;
            }
        }

    }
}