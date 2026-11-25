# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        prev, curr = None, head

        while curr:
            temp = curr.next #save next
            curr.next = prev #set next to prev
            prev  = curr #set prev to curr 
            curr = temp # set curr to temp
        return prev

            
            