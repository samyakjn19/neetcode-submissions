class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        n =len(nums)
        hs = set(nums)
        a =len(hs)


        if a<n:
            return True

        return False

        