class Solution:
    def reverseString(self, s: List[str]) -> None:
        n =len(s)-1
        st=0

        while st<=n:
            s[st],s[n] = s[n], s[st]
            st+=1
            n-=1


        

        
        