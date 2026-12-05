class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        hm ={}


        for i in range(len(nums)):
          
            b = target-nums[i]

            if b in hm:

                return [hm.get(b),i]
            
            hm[nums[i]] = i

        return [-1,-1]

        