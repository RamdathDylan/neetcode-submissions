class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        #U: In this problem were checking to see if two strings contain the same letters
        #P: I'll check the letters used and the freq of letters used in both string to determine if theyre using thesameletters 
        #I:
        s_dict = {}
        t_dict = {}
        for char in s:
            if char in s_dict:
                s_dict[char]+=1
            else:
                s_dict[char]=1
        for char in t:
            if char in t_dict:
                t_dict[char]+=1
            else:
                t_dict[char]=1
        return t_dict == s_dict

        #for char in s:
         #  s_dict[char] = s_dict.get(char,0)+1

        #for char in t:
         #   t_dict[char] = t_dict.get(char, 0)+1

        #return s_dict==t_dict

        #E: my solution uses a O(n+m) time and O(1) space complexity