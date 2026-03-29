import java.util.Scanner;

public class PrintDigit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        int temp = n, digit = 0;
        while (temp != 0) {
            temp /= 10;
            digit++;
        }

        for(int i = digit-1; i >= 0; i--) {
            int fact = (int)Math.pow(10, i);
            System.out.println(n/fact);
            n %= fact;
        }
        sc.close();
    }

}