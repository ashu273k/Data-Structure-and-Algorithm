import java.util.Scanner;

public class PrintIncreasing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        printIncreasing(n);
        sc.close();
    }

    private static void printIncreasing(int n) {
        if (n == 0) return;
        printIncreasing(n-1);
        System.out.println(n);
    }
}