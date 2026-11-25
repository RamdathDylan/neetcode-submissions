class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        #U: This problem is asking me to return the indicies of twointegers that add up to the target value.
        #M: I can compare every value to each other
        #P:  2 loops
        for i in range(len(nums)):
            for j in range(i+1,len(nums)):
                if nums[i] + nums[j] == target:
                    return [i, j]
        return []