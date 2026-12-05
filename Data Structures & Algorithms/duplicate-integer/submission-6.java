class Solution {
    public boolean hasDuplicate(int[] nums) {
        int k = nums.length;
        HashSet<Integer> hs = new HashSet();
        for(int n=0;n<k;n++){
            hs.add(nums[n]);
        }
        int a  = hs.size();
        if(k>a){
            return true;
        }
        return false;
 
    }
}
