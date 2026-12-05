class Solution {
    public int[] twoSum(int[] nums, int target) {
       int n = nums.length;

       HashMap<Integer,Integer> hm = new HashMap<>();

       for(int i=0;i<n;i++){
        int b = target-nums[i];
        if(hm.containsKey(b) && hm.get(b) != i){
           return new int[] {hm.get(b),i};
       }


        hm.put(nums[i],i);
       }


       return new int[] {};





        
    }
}
