class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        //count how many times each element appears
        for (int element : nums) {
            map.put(element, map.getOrDefault(element, 0) + 1);
        }

        //return the element that appears more than n / 2 times
        for (int key : map.keySet()) {
            if (map.get(key) > nums.length / 2) {
                return key;
            }
        }
    return 0;
    }
}

/*
U - Given an array of integers, we need to return the majority element, which is the element that appears more than n / 2 times. The problem guarantees that the array is not empty and that a majority element always exists.

M - When dealing with frequency, we can use a hash map to track how often each element appears in the array. This gives us linear time and linear space.

P - Create a hash map where the key is an element and the value is the number of times it appears. Loop through the array, and for each element, increment its count in the map. Then loop through the map's keys and return the key whose count is greater than n / 2.

I - See above for implementation.

R - See above for review.

E - We loop through the n elements once to build the map, and the map lookups and inserts are O(1) on average. The second loop goes through at most n keys. The total time complexity is O(n). The space complexity is O(n), since in the worst case the map stores close to n / 2 distinct elements.
*/