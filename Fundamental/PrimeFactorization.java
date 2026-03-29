import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        sc.close();
        primeFactorization(n);
    }

    public static void primeFactorization(int n) {

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                while (n%i == 0) {
                    System.out.print(i + " ");
                    n = n/i;
                }
            }
        }
    }

    public static boolean isPrime(int n) {
        int count = 0;
        for (int i = 1; i*i <= n; i++) {
            if (n%i == 0) {
                count++;
            }
        } 

        if (count == 1) {
            return true;
        } else {
            return false;
        }

    }
}
