import java.util.Scanner;

public class Power {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int power = pow(x, n);
        System.out.println(power); 
        sc.close();
    }

    public static int pow(int x, int n) {
        if (n == 0) return 1;
        int xpnb2 = pow(x, n/2)*pow(x, n/2);
        if(n%2 == 0) {
            return xpnb2;
        } else {
            return x * xpnb2;
        }

        /* Linear
         * return n*pow(x, n-1);
         */
        
    }
}
