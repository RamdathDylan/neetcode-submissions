class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs.length == 0 ){
            return new ArrayList<>();    
        }    

        HashMap<String, List<String>> map = new HashMap<>();

        for(String key : strs){ 

            char[] chars = key.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);

            if(map.containsKey(sortedKey)){
                map.get(sortedKey).add(key);
            }else{
                List<String> list = new ArrayList<>();
                list.add(key);
                map.put(sortedKey, list);
            }
        }
        return new ArrayList<>(map.values());
    }
}


/*
U - We are given an array of strings. We must return a list of lists, where each inner list holds strings that are anagrams of each other.

M - Anagrams suggest a hash map. If we sort each string's characters, every anagram produces the same sorted key, so we can use that key to group the strings together.

P - First, handle the edge case: if the array is empty, return an empty list. Next, create a hash map where the key is the sorted version of a string and the value is a list of the original strings that share that key. For each string, sort its characters to build the key. If the key already exists in the map, add the string to its list. Otherwise, create a new list with the string and put it in the map. Finally, return the map's values as a list of lists.

I - See above for implementation.

R - See above for review.

E - We loop through the n strings once. For each string, we sort its characters, which takes O(k log k) time, where k is the maximum length of a string. Building the key and the map lookup take O(k), so sorting dominates. The total time complexity is O(n · k log k). The space complexity is O(n · k), since the map stores every string along with its sorted key.
*/
