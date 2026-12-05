class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        i=0

        for a in range(i,len(nums)):
            for b in range(i+1,len(nums)):
                if nums[a] + nums[b] == target:
                    return [a,b]
            i +=1
        