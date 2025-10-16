package com.example.demo;

import lombok.Data;

/**
 * 双向链表
 */
@Data
public class Node {
    public int key;

    public int value;

    public Node next;

    public Node prev;

    public Node(int key, int value) {
        this.key = key;
        this.value = value;
    }

    public Node(int key, int value, Node next, Node prev) {
        this.key = key;
        this.value = value;
        this.next = next;
        this.prev = prev;
    }

    public Node(){

    }
}
