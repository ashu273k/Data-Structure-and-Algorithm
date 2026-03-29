public class Main {

    public static void main(String[] args) {
        TrieNode root = new TrieNode();
        root.insert(root, "FIRES");
        root.insert(root, "FIRST");
        root.insert(root, "RAN");
        System.out.println(root.search(root, "RANI"));
    }
}