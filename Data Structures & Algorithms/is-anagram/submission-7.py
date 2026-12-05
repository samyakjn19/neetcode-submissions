class Solution:
    def isAnagram(self, s: str, t: str) -> bool:

        hm={}
        hs={}

        for a in s :
            if a not in hm:
                hm[a] =1

            else:
                hm[a] = hm.get(a) +1

        for a in t :
            if a not in hs:
                hs[a] =1

            else:
                hs[a] = hs.get(a) +1

        if hs ==hm:
            return True

        return False
        