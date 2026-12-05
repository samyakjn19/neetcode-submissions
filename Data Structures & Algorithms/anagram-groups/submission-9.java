class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

           HashMap<String , List<String>> hs = new HashMap();

           for(String sc: strs){
            char[] ch = sc.toCharArray();
            Arrays.sort(ch);
        
            String st = String.valueOf(ch);
            hs.putIfAbsent(st, new ArrayList<String>());
            hs.get(st).add(sc);
            


           }

           return new ArrayList<>(hs.values());














        // HashMap<String,List<String>> hs = new HashMap<>();

        // for(String sc : strs){
        //   char[] ch = sc.toCharArray();
        //   Arrays.sort(ch);
        //   String st = new String(ch);
        //   hs.putIfAbsent(st,new ArrayList<String>());
        //   hs.get(st).add(sc);
        // }

        // return new ArrayList<>(hs.values());        
    }
}
