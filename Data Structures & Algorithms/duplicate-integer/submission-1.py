class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
         #U: We're given an array of integers and we need to check if there are any duplicates in the array (Every integer must be unique)
         #M: Frequency hashmap or set
         #P: When approaching this problem i can either compare the original length of the array to a set of the array that way duplicates are deleted, or i can put the list into a hashmap then compare lengths or check frequencies, I opt for th usage of a set due to code readbility and ease of programming.
         # x is set of list
         # compare lengths
         # return based on lengths if == then true else false
         #I: 
         #first implementation
         return len(set(nums))!=len(nums)

         #second implementation 
         my_dict = {}
         for item in nums:
            my_dict[item] = my_dict.get(item,0)+1

         return len(my_dict)!= len(nums)    
         #R:  test cases
         #E:  my time complexity is O(n) and so is my space complexicty O(n)
        