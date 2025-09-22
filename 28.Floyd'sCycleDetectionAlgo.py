# Floyd’s Cycle Detection Algorithm is a pointer algorithm used to detect cycles in a linked list.
# It uses two pointers — a slow pointer and a fast pointer — 
# which move at different speeds to find if a loop exists.

# Explanation

# We start with two pointers, slow and fast, both at the head of the linked list.

# The slow pointer moves one step at a time, while the fast pointer moves two steps at a time.

# If there is no cycle, the fast pointer will eventually reach None.

# If there is a cycle, the fast pointer will eventually meet the slow pointer inside the loop.

# This method works in O(n) time and O(1) space.

class Node:
    def __init__(self, val):
        self.val = val
        self.next = None

head = Node(1)
head.next = Node(2)
head.next.next = Node(3)
head.next.next.next = Node(4)
head.next.next.next.next = Node(5)

head.next.next.next.next = head.next

def has_cycle(head):
    slow = head
    fast = head

    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next

        if slow == fast:
            return True
        
    return False 

result = has_cycle(head)
print("Cycle Detected ?", result);

        

