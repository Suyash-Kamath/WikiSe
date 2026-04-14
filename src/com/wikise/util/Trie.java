package com.wikise.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Basic trie implementation used for fast membership checks.
 */
public final class Trie {

    private static final class Node {
        private final Map<Character, Node> children = new HashMap<Character, Node>();
        private boolean terminal;
    }

    private final Node root;

    /**
     *  Default contructor
     */
    public Trie() {
        root = new Node();
    }

    /**
     *  Contructor that takes a String[] of words to add
     *
     *  @param sa a String[] of words to be added
     */
    public Trie(String[] sa) {
        this();
        for (String s : sa) {
            add(s);
        }
    }

    /**
     *  Constructor that takes a Collection<String> of words to add
     *
     *  @param sc a Collection<String> of words to be added
     */
    public Trie(Collection<String> sc) {
        this();
        for (String s : sc) {
            add(s);
        }
    }

    /**
     *  Adds a string to the trie
     *
     *  @param s String to add to the trie
     */
    public void add(String s) {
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
        currNode.terminal = true;
    }

    /**
     *  Adds a String[] of words to the trie
     *
     *  @param sa String[] to add to the trie
     */
    public void addAll(String[] sa) {
        for (String s: sa)
            add(s);
    }

    /**
     *  Adds a Collection<String> of words to the trie
     *
     *  @param sc Collection<String> to add to the trie
     */
    public void addAll(Collection<String> sc) {
        for (String s: sc)
            add(s);
    }

    /**
     *  Returns true iff the String is in the trie
     *
     *  @param s query
     *  @return true if the query is in the trie
     */
    public boolean contains(String s) {
        Node currNode = root;
        for (int i = 0, n = s.length(); i < n; i++) {
            Character c = Character.valueOf(s.charAt(i));
            Node nextNode = currNode.children.get(c);
            if (nextNode == null) {
                return false;
            }
            currNode = nextNode;
        }
        return currNode.terminal;
    }

}
