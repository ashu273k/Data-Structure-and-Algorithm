public class LongestPalindrome {

    public static int llp(String s, int start, int end) {

        if (start < 0 || end > s.length()-1) {
            return 0;
        }

        if (start >= end) {
            return 1;
        }

        int length = 0;
        if (s.charAt(start) == s.charAt(end)) {
            length = 2 + llp(s, start+1, end-1);
        } else {
            length = Math.max(llp(s, start-1, end), llp(s, start, end-1));
        }
        return length;
    }

    public static void main(String[] args) {
        String s = "bmpaefgpxymedb";
        System.out.println(llp(s, 0, s.length()-1));
    }
}