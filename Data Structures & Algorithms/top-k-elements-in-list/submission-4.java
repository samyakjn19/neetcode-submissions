class Solution {
    public int[] topKFrequent(int[] nums, int k) {
 HashMap<Integer,Integer> hs = new HashMap();
for (int sc : nums) {
    hs.put(sc, hs.getOrDefault(sc, 0) + 1);
}

 PriorityQueue<Integer> pq = new PriorityQueue<>((e1,e2) -> hs.get(e1) - hs.get(e2));

 for(int num : hs.keySet()){
      pq.add(num);
   if(pq.size()>k){

    pq.poll();
   }


}

int[] rest = new int[k];
for(int i=0;i<k;i++){
   rest[i] = pq.poll();
}



return rest;
        
    }
}
