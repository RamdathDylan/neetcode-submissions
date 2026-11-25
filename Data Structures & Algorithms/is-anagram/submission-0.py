class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        #U: were checking to see if the two input strings are anagrams of one another 
        #meaning they consist of the same letters and same freq of letters. 
        #Edge Cases: empty list ([])       
        #M: hash (Freq)
        #P: put the strings into seperate freq dictionaries and compare 
        # freqs = {}
        # freqt = {}
        # loop through adding each item into each dict
        #comapare resutls
        #I: 
        freqs = {}
        freqt = {}
        for item in s:
            freqs[item] = freqs.get(item,0)+1
        for item in t:
            freqt[item] = freqt.get(item,0)+1

        if freqt == freqs:
            return True
        return False

        
