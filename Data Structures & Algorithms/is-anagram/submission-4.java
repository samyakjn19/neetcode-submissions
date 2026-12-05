class Solution {
    public boolean isAnagram(String s, String t) {
        int k = s.length();
        int m = t.length();
        if(k == m){
            char[] chara = new char[k];
            char[] charb = new char[m];
            chara = s.toCharArray();
            Arrays.sort(chara);
            charb = t.toCharArray();
            Arrays.sort(charb);

            if(Arrays.equals(chara,charb)){
                return true;
            }








        }

        return false;

    }
}
