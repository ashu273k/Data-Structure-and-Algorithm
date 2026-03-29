import java.util.ArrayList;
import java.util.Scanner;

public class GenerateSubset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many element you wanted? ");
        int n = sc.nextInt();
        ArrayList<Integer> A = new ArrayList<>();
        System.out.println();
        System.out.print("Enter elements value: ");
        for (int i  = 0; i < n; i++) {
            A.add(sc.nextInt());
        }
        sc.close();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        generateSubset(result, temp, A, 0);
        System.out.println(result.toString());

    }

     public static void generateSubset(ArrayList<ArrayList<Integer>> result, ArrayList<Integer> currArr, ArrayList<Integer> A, int idx) {
        if (idx == A.size()) {
            result.add(new ArrayList<>(currArr));
            return;
        }
        currArr.add(A.get(idx));
        generateSubset(result, currArr, A, idx + 1);
        currArr.remove(currArr.size() - 1);
        generateSubset(result, currArr, A, idx +1);

    }
}
