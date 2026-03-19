package com.learn.ml.algorithm.linkedlist;

/**
 * 反转链表
 * 时间复杂度：O(n)，其中n是链表长度
 * 空间复杂度：O(1)
 */
public class ReverseLinkedList {
    
    /**
     * 反转链表算法实现
     * @param head 链表头节点
     * @return 反转后的链表头节点
     */
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null; // 前一个节点
        ListNode curr = head; // 当前节点
        
        while (curr != null) {
            // 保存下一个节点
            ListNode next = curr.next;
            // 反转当前节点的指针
            curr.next = prev;
            // 移动prev和curr指针
            prev = curr;
            curr = next;
        }
        
        // prev现在指向反转后的链表头节点
        return prev;
    }
    
    /**
     * 递归实现反转链表
     * @param head 链表头节点
     * @return 反转后的链表头节点
     */
    public static ListNode reverseListRecursive(ListNode head) {
        //  base case
        if (head == null || head.next == null) {
            return head;
        }
        
        // 递归反转剩余部分
        ListNode newHead = reverseListRecursive(head.next);
        // 调整指针
        head.next.next = head;
        head.next = null;
        
        return newHead;
    }
    
    /**
     * 打印链表
     * @param head 链表头节点
     */
    public static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
    
    /**
     * 测试反转链表
     */
    public static void main(String[] args) {
        // 创建链表：1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        System.out.println("原始链表：");
        printList(head);
        
        // 测试迭代版
        ListNode reversedHead = reverseList(head);
        System.out.println("反转后（迭代版）：");
        printList(reversedHead);
        
        // 再次反转回去，以便测试递归版
        head = reverseList(reversedHead);
        System.out.println("再次反转回原始链表：");
        printList(head);
        
        // 测试递归版
        reversedHead = reverseListRecursive(head);
        System.out.println("反转后（递归版）：");
        printList(reversedHead);
    }
}