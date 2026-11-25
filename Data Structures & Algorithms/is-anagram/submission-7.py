class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        sHash = {}
        for char in s: 
            if char in sHash:
                sHash[char] += 1 
            else:
                sHash[char] = 1
        
        tHash = {}

        for char in t: 
            if char in tHash:
                tHash[char] = tHash[char] + 1 
            else:
                tHash[char] = 1       

        return sHash == tHash
