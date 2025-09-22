# Merging two sorted linked lists means combining their nodes into a 
# single linked list that is sorted in non-decreasing order.
# We do this by repeatedly choosing the smaller front node from the two lists and 
# attaching it to the result — 
# no new node values needed, just relinking.

# Explanation

# We commonly use an iterative approach with a dummy (sentinel) node and a tail pointer:

# Create a dummy node to simplify edge cases (empty lists, head replacement).

# Walk through both lists: at each step compare the current nodes and attach the smaller one to tail.

# Advance the pointer (and tail) from the list we took a node from.

# When one list finishes, attach the remaining part of the other list.
# Time complexity: O(n + m) where n and m are lengths of the two lists.
# Space complexity: O(1) extra (we reuse existing nodes; only the dummy is extra).

class ListNode:
    def __init__(self, val = 0, nxt = None):
        self.val = val
        self.next = nxt

def merge_two_sorted_lists(l1, l2):
    dummy = ListNode()
    tail = dummy

    while l1 is not None and l2 is not None:
        if l1.val <= l2.val:
            tail.next = l1
            l1 = l1.next
        else:
            tail.next = l2
            l2 = l2.next
        tail = tail.next

    if l1 is not None:
        tail.next = l1
    else:
        tail.next = l2

    return dummy.next

def build_list(vals):
    dummy = ListNode()
    tail = dummy
    for v in vals:
        tail.next = ListNode(v)
        tail = tail.next
    return dummy.next

def to_list(head):
    res = []
    curr = head
    while curr is not None:
        res.append(curr.val)
        curr = curr.next
    return res

a = build_list([1, 3, 5])
b = build_list([2, 4, 6])
merged = merge_two_sorted_lists(a, b)
print(to_list(merged))
        