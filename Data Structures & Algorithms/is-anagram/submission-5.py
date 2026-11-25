class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        map_S = {}
        map_T = {}
        for char in s:
            if char in map_S:
                map_S[char] += 1
            else:
                map_S[char] = 1
        for char in t:
            if char in map_T:
                map_T[char] += 1
            else:
                map_T[char] = 1
        return map_S == map_T