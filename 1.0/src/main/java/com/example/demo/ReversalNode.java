package com.example.demo;

/**
 * 单链表反转 reversal
 */
public class ReversalNode {
    //颠倒 reverse
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode current = head;
        ListNode next = null;
        while (current != null){
            next = current.next;
            current.next = prev;
            //记录头节点
            prev = current;
            //改变下一个指针的指向
            current = next;
        }
        return prev;
    }

    public static void printList(ListNode head){
        ListNode current = head;
        while (current != null){
            System.out.println(current.val + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 创建链表: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.println("原始链表:");
        ReversalNode.printList(head);

        // 反转链表
        ListNode reversedHead = ReversalNode.reverse(head);

        System.out.println("反转后的链表:");
        ReversalNode.printList(reversedHead);
    }
}
