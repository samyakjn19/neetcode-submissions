class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        ch =strs[0]
        ans =""

        for a in strs:
            if a.startswith(ch):
                continue

            else:
                while not a.startswith(ch):

                    ch = ch[:-1]


        return ch
        
        