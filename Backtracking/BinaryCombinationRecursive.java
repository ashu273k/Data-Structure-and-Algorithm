import java.util.Scanner;

public class BinaryCombinationRecursive {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the input: ");
        int n = sc.nextInt();
        sc.close();
        char[] ch = new char[n];
        generateBinaryString(ch, 0);


    }

    public static void generateBinaryString(char[] curr, int idx) {
        if (idx == curr.length) {
            System.out.println(new String(curr));
            return;
        }

        curr[idx] = '0';
        generateBinaryString(curr, idx+1);
        curr[idx] = '1';
        generateBinaryString(curr, idx+1);
    }
}
