package leetcode.editor.cn;

import utils.ListNode;
import utils.TestIntArr;

class Solution2 {

    public static void main(String[] args) {

        // 调用输入方法
        int[] arr1 = new TestIntArr().getIntArrExample();
        int[] arr2 = new TestIntArr().getIntArrExample();

        ListNode l1 = new ListNode(arr1);
        ListNode l2 = new ListNode(arr2);
        System.out.println(new Solution2().addTwoNumbers2(l1, l2));
    }


    // 法一
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode node = l1, preL1 = null;
        int flag = 0;

        while (l1 != null && l2 != null) {
            int val = l1.val + l2.val + flag;
            if (val > 9) {
                l1.val = val % 10;
                flag = 1;
            } else {
                l1.val = val;
                flag = 0;
            }
            preL1 = l1;
            l1 = l1.next;
            l2 = l2.next;
        }

        if (l2 != null) {
            preL1.next = l2;
            l1 = preL1.next;
        }

        while (l1 != null && l1.next != null) {
            int val = l1.val + flag;
            if (val > 9) {
                l1.val = val % 10;
                flag = 1;
            } else {
                l1.val = val;
                flag = 0;
            }
            l1 = l1.next;
        }

        // 处理最后可能进1的情况
        if (l1 != null) {
            if (l1.val == 9 && flag == 1) {
                ListNode last = new ListNode(1);
                l1.val = 0;
                l1.next = last;
            } else {
                l1.val = flag + l1.val;
            }
        } else {
            if (flag == 1) {
                ListNode last = new ListNode(1);
                preL1.next = last;
            }
        }

        return node;
    }

    // 法2
    public ListNode addTwoNumbers2(ListNode l1, ListNode l2) {

        ListNode head = null, tail = null;
        int flag = 0;

        while (l1 != null || l2 != null) {
            int val1 = l1 == null ? 0 : l1.val;
            int val2 = l2 == null ? 0 : l2.val;
            int val = val1 + val2 + flag;
            flag = val > 9 ? 1 : 0;
            if (head == null) {
                head = tail = new ListNode(val % 10);
            } else {
                tail.next = new ListNode(val % 10);
                tail = tail.next;
            }
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        if (flag == 1) {
            tail.next = new ListNode(1);
        }

        return head;
    }
}