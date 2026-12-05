class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int a = t.length();

        if(n != a){
          return false;
        }

        char[] ar = s.toCharArray();
        Arrays.sort(ar);
        char[] arr = t.toCharArray();
        Arrays.sort(arr);

         //return String.valueOf(ar).equals(String.valueOf(arr));

         return Arrays.equals(ar,arr);





    }
}
