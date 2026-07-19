package trie;

import java.util.HashMap;

public class TrieNode {
    HashMap<Character, TrieNode> children;
    boolean isEndOfWord;
    String word;

    public TrieNode() {
        children = new HashMap<>();
        isEndOfWord = false;
        word = null;
    }
}
