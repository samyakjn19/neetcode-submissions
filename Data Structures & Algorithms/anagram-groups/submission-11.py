class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        hm =defaultdict(list)

        for a in strs:
            hs = ''.join(sorted(a))

            hm[hs].append(a)


        return list(hm.values())

            

            
            
        