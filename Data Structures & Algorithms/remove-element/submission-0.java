class Solution {
    public int removeElement(int[] nums, int val) {
        
        // k marks where the next element that isn't val gets written
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            // keep any element that isn't val by copying it to index k
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}

/*
U - Given an array of integers (nums) and an integer (val), we must remove every instance of val from nums in place. We return k, the number of elements not equal to val, and the first k elements of nums must be those elements. The order of the elements may change, and anything after index k doesn't matter.

M - Two pointers.

P - Use two pointers: i reads every element, and k marks the next position to write a kept element. For each element, if it isn't val, copy it to nums[k] and increment k. If it is val, skip it. When the loop ends, the first k elements are all the values we kept, so we return k. An empty array needs no special case, since the loop never runs and we return 0.
I - See above for implementation.

R - See above for review.

E - We loop through the n elements once and do O(1) work for each, so the time complexity is O(n). We modify the array in place using only two integer variables, so the space complexity is O(1).
*/