package com.learn.ml.algorithm.linkedlist;

/**
 * 检测环形链表
 * 时间复杂度：O(n)，其中n是链表长度
 * 空间复杂度：O(1)
 */
public class DetectCycle {
    
    /**
     * 检测链表是否有环
     * @param head 链表头节点
     * @return 如果有环返回true，否则返回false
     */
    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        
        // 快慢指针
        ListNode slow = head; // 慢指针，每次移动一步
        ListNode fast = head.next; // 快指针，每次移动两步
        
        // 当快指针和慢指针相遇时，说明有环
        while (slow != fast) {
            // 如果快指针到达链表末尾，说明无环
            if (fast == null || fast.next == null) {
                return false;
            }
            
            slow = slow.next; // 慢指针移动一步
            fast = fast.next.next; // 快指针移动两步
        }
        
        return true;
    }
    
    /**
     * 测试检测环形链表
     */
    public static void main(String[] args) {
        // 创建一个无环链表：1 -> 2 -> 3 -> 4 -> 5
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);
        
        System.out.println("无环链表：" + hasCycle(head1));
        
        // 创建一个有环链表：1 -> 2 -> 3 -> 4 -> 5 -> 2
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);
        head2.next.next.next = new ListNode(4);
        head2.next.next.next.next = new ListNode(5);
        head2.next.next.next.next.next = head2.next; // 环：5 -> 2
        
        System.out.println("有环链表：" + hasCycle(head2));
    }
}