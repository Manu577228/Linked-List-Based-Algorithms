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

class Node {
    int data;       // Store node's value
    Node next;      // Pointer to next node

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;      // Start of the linked list

    // Append node at the end
    void append(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    // Create loop for testing
    void createLoop(int pos) {
        if (pos == 0) return;
        Node loopStart = head;
        for (int i = 1; i < pos; i++) {
            loopStart = loopStart.next;
        }
        Node end = head;
        while (end.next != null) {
            end = end.next;
        }
        end.next = loopStart;  // Create loop
    }

    // Detect and remove loop
    void detectAndRemoveLoop() {
        Node slow = head, fast = head;
        // Step 1: Detect loop
        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                System.out.println("Loop detected at node: " + slow.data);
                break;
            }
        }
        if (slow != fast) {
            System.out.println("No loop detected");
            return;
        }

        // Step 2: Find start of loop
        slow = head;
        Node prev = null;
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // Step 3: Remove loop
        prev.next = null;
        System.out.println("Loop removed. Loop started at node: " + slow.data);
    }

    // Print linked list
    void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("None");
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        for (int i = 1; i <= 6; i++) {
            ll.append(i);
        }

        ll.createLoop(3);          // Creates a loop connecting last node to node with value 3
        ll.detectAndRemoveLoop();
        ll.printList();
    }
}
