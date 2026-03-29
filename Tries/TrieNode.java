import java.util.HashMap;

public class TrieNode {
    HashMap<Character, TrieNode> map;
    boolean isEnd;
    public TrieNode() {
        map = new HashMap<Character, TrieNode>();
        isEnd = false;
    }

    public TrieNode insert(TrieNode root, String word) {
        if (root == null) root = new TrieNode();
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (!curr.map.containsKey(ch)) {
                curr.map.put(ch, new TrieNode());
            }
            curr = curr.map.get(ch);
        }
        curr.isEnd = true;
        return root;
    }

    public boolean search(TrieNode root, String word) {
        if (root == null) return false;
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (node == null) {
                return false;
            }
            node = node.map.get(ch);
        }
        return node.isEnd;
    }
}