package model;

public class Node <K,V> {
    public K key;
    public V value;
    Node<K,V> next;
    Node<K,V> prev;

    public Node(K key, V value){
        this.key = key;
        this.value = value;
        this.next = null;
        this.prev = null;
    }
}
