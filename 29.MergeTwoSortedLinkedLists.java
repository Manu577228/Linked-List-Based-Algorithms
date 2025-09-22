/* ----------------------------------------------------------------------------  */
/*   ( The Authentic JS/JAVA CodeBuff )                                          */
/* ___ _                      _              _                                  */
/* | _ ) |_  __ _ _ _ __ _ __| |_ __ ____ _ (_)                                */
/* | _ \ ' \/ _` | '_/ _` / _` \ V  V / _` || |                                */
/* |___/_||_\__,_|_| \__,_\__,_|\_/\_/\__,_|/ |                                */
/*                                        |__/                                 */
/* --------------------------------------------------------------------------   */
/*    Youtube: https://youtube.com/@code-with-Bharadwaj                         */
/*    Github : https://github.com/Manu577228                                   */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio         */
/* -----------------------------------------------------------------------  */

class ListNode {
    int val;            // stores the node's value
    ListNode next;      // points to the next node
    ListNode(int v) {   // constructor for creating a node
        val = v;
        next = null;
    }
}

public class MergeTwoSortedLists {
    
    // Merging two sorted linked lists into one sorted list
    static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0); // dummy node to simplify head handling
        ListNode tail = dummy;            // tail always points to last node of merged list
        
        // run until either l1 or l2 becomes null
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {      // choose from l1 if it's smaller or equal
                tail.next = l1;          // attach l1 node to merged list
                l1 = l1.next;            // move to next in l1
            } else {
                tail.next = l2;          // attach l2 node to merged list
                l2 = l2.next;            // move to next in l2
            }
            tail = tail.next;            // move tail to the attached node
        }
        
        // one of the lists is finished, attach the remaining part of the other
        if (l1 != null) {
            tail.next = l1;
        } else {
            tail.next = l2;
        }
        
        return dummy.next;               // return head of merged list (skip dummy)
    }

    // helper to build linked list from array (for demo)
    static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : arr) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    // helper to print linked list as array
    static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            head = head.next;
            if (head != null) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        ListNode a = buildList(new int[]{1, 3, 5});  // first sorted list
        ListNode b = buildList(new int[]{2, 4, 6});  // second sorted list
        ListNode merged = mergeTwoLists(a, b);       // merge them
        printList(merged);                           // print result
    }
}
