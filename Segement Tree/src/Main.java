public class Main {
    public static void main(String[] args) {
        int[] arr = {8, 7, 4, 2, 5, 3, 1, 10};
        SegmentTree sgt = new SegmentTree(arr);
        System.out.print(sgt.query(2, 6));
    }
}
