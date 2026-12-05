class Solution {
    public int[] productExceptSelf(int[] nums) {
int k = nums.length;
  int[] prod = new int[k];
  prod[0] = nums[0];
  for(int i=1;i<k;i++){
    prod[i] = nums[i]*prod[i-1];

  }
  int suffix = 1;
  
      for(int i=k-1;i>0;i--){
        prod[i] = prod[i-1] * suffix;
        suffix = suffix*nums[i];
      }

      prod[0] = suffix;


        return prod;
    }
}  
