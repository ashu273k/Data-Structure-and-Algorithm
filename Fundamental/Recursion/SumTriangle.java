public class SumTriangle {
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        sumTriangle(arr);
    }
    
    public static void sumTriangle(int[] arr) {
        int n = arr.length;
        if (n == 1 ) {
            System.out.println(arr[0]);
            return;
        }

        int[] nums = new int[n-1];
        for (int i = n-2; i >= 0; i--) {
            nums[i] = arr[i] + arr[i+1];
        }
        sumTriangle(nums);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
