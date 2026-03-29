import java.util.ArrayList;
import java.util.Scanner;

public class ValidParenthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the even digit: ");
        int N = sc.nextInt();
        sc.close();
        if ((N&1) == 1) {
            System.out.println("Please enter even digit!!");
        } else {
            System.out.println("Yay!!");
            ArrayList<ArrayList<Character>> result = new ArrayList<>();
            int remainingOpening = N/2;
            int remainingClosing = N/2;
            ArrayList<Character> current = new ArrayList<>();
            generateParentheses(result, remainingOpening, remainingClosing, current);
            System.out.println(result.toString());
        }
    }

    static void generateParentheses(ArrayList<ArrayList<Character>> ans, int remainingOpening, int remainingClosing, ArrayList<Character> currSequence) {
        if (remainingClosing == 0 && remainingOpening == 0) {
            ans.add(currSequence);
            return;
        }
        if (remainingOpening >= remainingClosing) {

            currSequence.add('(');
            generateParentheses(ans, remainingOpening-1, remainingClosing, currSequence);
        }
        if (remainingClosing > remainingOpening) {
            currSequence.add(')');
            generateParentheses(ans, remainingOpening, remainingClosing-1, currSequence);
        }
        return;
    }
    
}
