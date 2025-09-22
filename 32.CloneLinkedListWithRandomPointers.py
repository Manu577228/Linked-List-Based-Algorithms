# A Clone Linked List with Random Pointers is an algorithm 
# used to create a deep copy of a linked list where each node has two pointers:

# next → points to the next node.

# random → points to any node in the list (or None).

# The goal is to create a new list with the same structure and connections.

# Explanation

# Unlike a normal linked list, here each node also has a random pointer that can point anywhere.
# So, we need to copy not only the sequence (next) but also preserve the random relationships.

# Steps to clone:

# Insert copies of each node right after the original node.

# Assign random pointers to these copied nodes.

# Detach the original and cloned lists into two separate linked lists.

# This ensures we get an exact deep copy without losing random connections.

class Node:
    def __init__(self, val):
        self.val = val
        self.next = None
        self.random = None

def cloneLinkedList(head):
    if not head:
        return None
    curr = head
    while curr:
        new_node = Node(curr.val)
        new_node.next = curr.next
        curr.next = new_node
        curr = new_node.next

    curr = head
    while curr:
        if curr.random:
            curr.next.random = curr.random.next
        curr = curr.next.next

    curr = head
    clone_head = head.next
    while curr:
        copy = curr.next
        curr.next = copy.next
        if copy.next:
            copy.next = copy.next.next
        curr = curr.next

    return clone_head

def printList(head):
    res = []
    while head:
        rand = head.random.val if head.random else None
        res.append(f"({head.val}, random={rand})")
        head = head.next
    return res

if __name__ == "__main__":
    n1, n2, n3 = Node(1), Node(2), Node(3)

    n1.next, n2.next = n2, n3

    n1.random, n2.random, n3.random = n3, n1, n2

    print("Original List:", printList(n1))
    cloned = cloneLinkedList(n1)
    print("Cloned List:", printList(cloned))



    

