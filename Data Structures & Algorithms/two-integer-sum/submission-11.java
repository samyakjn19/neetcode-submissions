class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hs = new HashMap();
        for(int i =0;i<nums.length;i++){
              hs.put(nums[i], i);

               }
        
           for(int i =0;i<nums.length;i++){
            int a = nums[i];
            int b = target - a;

            if(hs.containsKey(b) && hs.get(b) != i){
                return new int[] {i,hs.get(b)};
            }

           }
   return new int[0] ;

    }
}
