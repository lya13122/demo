package com.example.demo;

import java.util.HashMap;

/**
 * 链表相关
 */
public class LruNode {

    //lru 最近最少排序算法 实现方式 hashMap + 双向链表
    private final int capacity;

    private final HashMap<Integer,Node> map;

    //哨兵节点
    private final Node head;

    private final Node tail;

    public LruNode(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key){
        Node node = map.get(key);
        if(node == null){
            return -1;
        }else {
            moveToHead(node);
        }
        return node.value;
    }

    public void put(int key,int value){
        Node node = map.get(key);
        if(node == null){
            //超过了存储长度则直接淘汰
            Node newNode = new Node(key,value);
            map.put(key,newNode);
            addNode(newNode);
            if(map.size() > capacity){
                Node tail1 = popTail();
                map.remove(tail1.key);
            }
        }else {
            node.value = value;
            moveToHead(node);
        }
    }

    private void addNode(Node node){
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node){
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private void moveToHead(Node node){
        removeNode(node);
        addNode(node);
    }

    private Node popTail(){
        Node node = tail.prev;
        removeNode(node);
        return node;
    }

    public static void main(String[] args) {
        LruNode node = new LruNode(2);
        node.put(1,1);
        node.put(2,2);
        System.out.println(node.get(1));
        node.put(3,3);
        System.out.println(node.get(2));
        node.put(4,4);
        System.out.println(node.get(1));
        System.out.println(node.get(3));
        System.out.println(node.get(4));
    }
}
