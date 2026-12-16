class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] ref = new int[26];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            ref[ch-'a']++;
        }
        for(int i=0; i<t.length(); i++){
            char ch = t.charAt(i);
            ref[ch - 'a']--;
        }
        for(int i=0; i<ref.length; i++){
            if(ref[i] != 0){
                return false;
            }
        }
        return true;
    }
}