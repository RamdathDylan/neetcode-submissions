class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
    #    U: Array of integers given plus a target index and we are asked to find 2 numbers in thr array to equal the target int

    #    M: two pointer 
    #    P:
    #    I:
        
        for i in range(len(nums)): 
            for j in range(i+1, len(nums)):
                if nums[i]+nums[j] == target:
                    return [i,j]
        return []