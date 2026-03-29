import java.util.Scanner;

public class BinaryCombination {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your input: ");
        int n = sc.nextInt(); 
        sc.close();

        int total = 1 << n;

        for (int i = 0; i < total; i++) {
            StringBuilder sb = new StringBuilder();
            for (int bit = total-1; bit >= 0 ; bit--) {
                System.out.println("Bit: " + bit);
                int digit = (i >> bit) & 1;
                System.out.print((i >> bit) + " ");
                sb.append(digit);
            }
            System.out.print(sb.toString());

            if (i != total - 1) {
                System.out.println(",");
            }
        }
    }
}