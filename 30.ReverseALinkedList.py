# Reversing a linked list means changing the direction of its pointers so that 
# the head becomes the tail and the tail becomes the head.
# In simpler terms, the first node becomes the last node, the second node becomes second last, and so on.

# Explanation

# A singly linked list consists of nodes where each node has:

# Data — the value stored in the node.

# Next — a pointer/reference to the next node.

# To reverse a linked list iteratively, we maintain three pointers:

# prev → initially None, will eventually point to the previous node.

# current → initially the head, points to the current node we are processing.

# next_node → temporarily stores the next node to move forward safely.

# Algorithm steps:

# Initialize prev = None and current = head.

# While current is not None:

# Store current.next in next_node.

# Point current.next to prev (reversing the link).

# Move prev to current.

# Move current to next_node.

# After the loop, prev will point to the new head of the reversed list.

class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList:
    def __init__(self):
        self.head = None

    def append(self, data):
        new_node = Node(data)
        if self.head is None:
            self.head = new_node
            return
        last = self.head
        while last.next:
            last = last.next
        last.next = new_node

    def print_list(self):
        temp = self.head
        while temp:
            print(temp.data, end = "-> ")
            temp = temp.next
        print("None")

    def reverse(self):
        prev = None
        current = self.head
        while current:
            next_node = current.next
            current.next = prev
            prev = current
            current = next_node
        self.head = prev

ll = LinkedList()
ll.append(1)
ll.append(2)
ll.append(3)
ll.append(4)

print("Original Linked List:")
ll.print_list()

ll.reverse()
print("Reversed Linked List:")
ll.print_list()

        