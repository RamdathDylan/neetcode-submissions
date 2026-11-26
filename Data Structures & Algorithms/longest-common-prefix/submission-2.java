class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        int length = 0;
        String longestPrefix = "";

        while (true) {
            Map<String, Integer> chars = new HashMap<>();

            for (String str : strs) {
             
                if (length > str.length()) {
                    return longestPrefix;
                }

                String prefix = str.substring(0, length);

                chars.put(prefix, chars.getOrDefault(prefix, 0) +1);

              
                if (chars.size() > 1) {
                    return longestPrefix;
                }
            }

            longestPrefix = strs[0].substring(0, length);
            length++;
        }
    }
}