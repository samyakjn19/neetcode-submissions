class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        hm ={}


        for a in nums:
            hm[a] = hm.get(a,0)+1

        sorted_map = sorted(hm.items(),key= lambda x:x[1], reverse =True)

        res = []

        for i in range(k):
            
            res.append(sorted_map[i][0])


        return res