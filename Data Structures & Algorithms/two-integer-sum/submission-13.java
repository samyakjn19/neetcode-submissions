class Solution {
    public int[] twoSum(int[] nums, int target) {

      int n = nums.length;

      HashMap<Integer,Integer> hm = new HashMap();
      for(int i=0;i<n;i++){

        hm.put(nums[i],i);

      }

       for(int i=0;i<n;i++){
      int  a = nums[i];
       int b = target - a;

       if(hm.containsKey(b) && hm.get(b) != i)

       
          return new int[] {i,hm.get(b)};
        
        

      }
      return new int[] {0,0};
     
      
      















      // // for(int i=0;i<n-1;i++){
      //   for(int j= i+1;j<n;j++){
      //     if(nums[i] + nums[j] == target){
      //       return new int[] {i,j};
      //     }
      //   }
      // }

      // return new int[] {0,0};








        
    }
}
