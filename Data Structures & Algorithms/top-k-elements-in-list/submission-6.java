class NumCom implements Comparable<NumCom> {
   int num,count;

   public NumCom(int num, int count){
    this.num = num;
    this.count = count;
   }
   public  int compareTo(NumCom a){
    return a.count - this.count;
   }




}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    HashMap<Integer,Integer> hs = new HashMap();
    for(int i = 0 ;i<nums.length;i++){
        hs.put(nums[i], hs.getOrDefault(nums[i],0) + 1);
    }
     PriorityQueue<NumCom> pq = new PriorityQueue();
     for(Map.Entry<Integer,Integer> a: hs.entrySet()){
        pq.offer(new NumCom(a.getKey(),a.getValue()));
        
    }
     int[] sam = new int[k];
     for(int i=0;i<k;i++){
        sam[i] = pq.poll().num;

     }

     return sam;

}}
