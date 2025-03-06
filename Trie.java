import java.util.ArrayList;
import java.util.List;

public class Trie {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord = false;
    }

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int index = c - 'a';
            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isEndOfWord = true;
    }

    public boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int index = c - 'a';
            if (node.children[index] == null) {
                return false;
            }
            node = node.children[index];
        }
        return node.isEndOfWord;
    }
    
    public List<String> autocomplete(String prefix) {
        List<String> results = new ArrayList<>();
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            int index = c - 'a';
            if (node.children[index] == null) {
                return results;
            }
            node = node.children[index];
        }
        dfs(node, prefix, results);
        return results;
    }

    private void dfs(TrieNode node, String prefix, List<String> results) {
        if (node.isEndOfWord) {
            results.add(prefix);
        }
        for (char c = 'a'; c <= 'z'; c++) {
            if (node.children[c - 'a'] != null) {
                dfs(node.children[c - 'a'], prefix + c, results);
            }
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("banana");
        trie.insert("grape");
        trie.insert("kiwi");
        trie.insert("app");
        trie.insert("application");
        trie.insert("apply");

        System.out.println(trie.search("apple"));  // true
        System.out.println(trie.search("grapes")); // false
        System.out.println(trie.search("cherry")); // false
        System.out.println(trie.search("kiwi")); // false
        
        System.out.println(trie.autocomplete("app")); // [app, apple, application, apply]
        
    }
}