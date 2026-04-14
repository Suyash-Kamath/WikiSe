package com.wikise.util;

import java.io.Serializable;
import java.util.HashMap;
import java.util.TreeSet;

/**
 * Trie that stores seek locations for terms.
 */
public class HashedTrie implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final class Node implements Serializable {
        private static final long serialVersionUID = 1L;
        private final HashMap<Character, Node> children = new HashMap<Character, Node>();
        private TreeSet<Integer> seekLocations;
    }

    private final Node root;

    public HashedTrie() {
        root = new Node();
    }

    /**
     * Returns seek locations if the term exists, null otherwise.
     */
    public TreeSet<Integer> contains(String s) {
        Node currNode = root;
        for (int i = 0, n = s.length(); i < n; i++) {
            Character c = Character.valueOf(s.charAt(i));
            Node nextNode = currNode.children.get(c);
            if (nextNode == null) {
                return null;
            }
            currNode = nextNode;
        }
        return currNode.seekLocations;
    }

    public void add(String s, int seekLocation) {
        Node currNode = root;
        for (int i = 0, n = s.length(); i < n; i++) {
            Character c = Character.valueOf(s.charAt(i));
            Node nextNode = currNode.children.get(c);
            if (nextNode == null) {
                nextNode = new Node();
                currNode.children.put(c, nextNode);
            }
            currNode = nextNode;
        }
        if (currNode.seekLocations == null) {
            currNode.seekLocations = new TreeSet<Integer>();
        }
        currNode.seekLocations.add(Integer.valueOf(seekLocation));
    }
}
