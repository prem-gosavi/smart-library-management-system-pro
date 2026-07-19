package trie;

import java.util.ArrayList;

public class Trie {

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // Insert Word
    public void insert(String word) {

        TrieNode current = root;

        word = word.toLowerCase();

        for (char ch : word.toCharArray()) {

            current.children.putIfAbsent(ch, new TrieNode());

            current = current.children.get(ch);

        }

        current.isEndOfWord = true;
        current.word = word;

    }

    // Search Prefix
    public boolean startsWith(String prefix) {

        TrieNode current = root;

        prefix = prefix.toLowerCase();

        for (char ch : prefix.toCharArray()) {

            if (!current.children.containsKey(ch)) {
                return false;
            }

            current = current.children.get(ch);

        }

        return true;

    }

    // Search By Prefix
    public ArrayList<String> searchByPrefix(String prefix) {
        ArrayList<String> result = new ArrayList<>();

        TrieNode current = root;
        prefix = prefix.toLowerCase();
        for (char ch : prefix.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return result;
            }

            current = current.children.get(ch);
        }
        collctWords(current, result);
        return result;
    }

    private void collctWords(TrieNode node, ArrayList<String> result) {
        if (node.isEndOfWord) {
            result.add(node.word);
        }
        for (TrieNode child : node.children.values()) {
            collctWords(child, result);
        }
    }
}
