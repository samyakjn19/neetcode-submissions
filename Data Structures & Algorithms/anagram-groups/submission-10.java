class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         int n = strs.length;

         HashMap<String,List<String>> hm = new HashMap<>();


        for (String a : strs) {
            char[] ar = a.toCharArray();
            Arrays.sort(ar);
            String q = new String(ar);
            if (!hm.containsKey(q)){
                 List<String> list = new ArrayList<>();
                            list.add(a);
                      hm.put(q, list);
        }
            else{
                hm.get(q).add(a);
        }


    }
   List<List<String>> ls = new ArrayList();
       for(List<String> vb: hm.values()){
        ls.add(vb);

       }
            
     
    // for(int i=0;i<hm.size();i++){
    //   ls.add(hm.gretur
    // }
    return ls;



        
    }
}
