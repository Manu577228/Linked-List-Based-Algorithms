# A loop in a linked list occurs when a node’s next pointer points to a previous node, creating a cycle.
# Detecting and removing this loop is crucial to prevent infinite traversals and memory issues.

# A common approach is Floyd’s Cycle-Finding Algorithm (Tortoise and Hare):

# Use two pointers, slow (moves 1 step) and fast (moves 2 steps).

# If there is a loop, slow and fast will eventually meet.

# To remove the loop, find the start node of the loop and set the previous node’s next to None.

class Node:
    def __init__(self, data):
        self.data = data
        self.next = None


class LinkedList:
    def __init__(self):
        self.head = None

    def append(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            return
        last = self.head
        while last.next:
            last = last.next
        last.next = new_node

    def create_loop(self, pos):
        if pos == 0:
            return
        loop_start = self.head
        for _ in range(pos - 1):
            loop_start = loop_start.next
        end = self.head
        while end.next:
            end = end.next
        end.next = loop_start

    def detect_and_remove_loop(self):
        slow = fast = self.head
        while slow and fast and fast.next:
            slow = slow.next
            fast = fast.next.next
            if slow == fast:
                print("Loop detected at node:", slow.data)
                break

        else:
            print("No loop detected")
            return

        slow = self.head
        prev = None
        while slow != fast:
            prev = fast
            slow = slow.next
            fast = fast.next

        prev.next = None
        print("Loop removed. Loop started at node:", slow.data)

    def print_list(self):
            current = self.head
            while current:
                print(current.data, end="-> ")
                current = current.next
            print("None")


ll = LinkedList()
for i in range(1, 7):
    ll.append(i)

ll.create_loop(3)
ll.detect_and_remove_loop()
ll.print_list()
