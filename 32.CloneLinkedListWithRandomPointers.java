/* ----------------------------------------------------------------------------  */
/*   ( The Authentic JS/JAVA CodeBuff )
 ___ _                      _              _ 
 | _ ) |_  __ _ _ _ __ _ __| |_ __ ____ _ (_)
 | _ \ ' \/ _` | '_/ _` / _` \ V  V / _` || |
 |___/_||_\__,_|_| \__,_\__,_|\_/\_/\__,_|/ |
                                        |__/ 
 */
/* --------------------------------------------------------------------------   */
/*    Youtube: https://youtube.com/@code-with-Bharadwaj                        */
/*    Github : https://github.com/Manu577228                                  */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio      */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

class Node {
    int val;
    Node next;
    Node random;

    Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

public class CloneRandomList {

    // Function to clone linked list
    static Node cloneLinkedList(Node head) {
        if (head == null) return null;

        // 1. Insert copied nodes right after original nodes
        Node curr = head;
        while (curr != null) {
            Node copy = new Node(curr.val); // Create copy of current node
            copy.next = curr.next;          // Link copy to next of current
            curr.next = copy;               // Place copy after current
            curr = copy.next;               // Move to next original node
        }

        // 2. Assign random pointers to copied nodes
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next; // Copy random to clone
            }
            curr = curr.next.next; // Skip to next original node
        }

        // 3. Separate original and copied lists
        curr = head;
        Node cloneHead = head.next;
        while (curr != null) {
            Node copy = curr.next;
            curr.next = copy.next;   // Restore original list
            if (copy.next != null) {
                copy.next = copy.next.next; // Fix clone links
            }
            curr = curr.next;
        }

        return cloneHead;
    }

    // Helper to print list with random pointers
    static List<String> printList(Node head) {
        List<String> res = new ArrayList<>();
        while (head != null) {
            String rand = (head.random != null) ? String.valueOf(head.random.val) : "null";
            res.add("(" + head.val + ", random=" + rand + ")");
            head = head.next;
        }
        return res;
    }

    // Main driver
    public static void main(String[] args) {
        // Create nodes
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);

        // Connect next pointers
        n1.next = n2;
        n2.next = n3;

        // Connect random pointers
        n1.random = n3;
        n2.random = n1;
        n3.random = n2;

        System.out.println("Original List: " + printList(n1));
        Node cloned = cloneLinkedList(n1);
        System.out.println("Cloned List:   " + printList(cloned));
    }
}
