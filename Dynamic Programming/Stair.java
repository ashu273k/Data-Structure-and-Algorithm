import java.util.Arrays;

public class Stair {
    public int climbStairs(int A) {
        int[] arr = new int[A+1];
        Arrays.fill(arr, -1);
        
        for(int i : arr) {
            System.out.print(i + " ");
        }
        return solve(A, arr);

    }

    public int solve(int N, int[] arr) {
        if (N <= 2) {
            arr[N] = N;
            return arr[N];
        }
        if (arr[N] == -1) {
            arr[N] = solve(N-1, arr) + solve(N-2, arr);
        } 
        return arr[N];

    }

    public static void main(String[] args) {
        Stair st = new Stair();
        int N = 1;
        System.out.println(st.climbStairs(N));
    }
}
