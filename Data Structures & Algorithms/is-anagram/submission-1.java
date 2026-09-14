class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>s1 = new HashMap<Character,Integer>();
        HashMap<Character,Integer>s2 = new HashMap<Character,Integer>();
        for(int i=0;i<s.length();i++){
             char key=s.charAt(i);
            s1.put(key,s1.getOrDefault(key,0)+1);
        }
        for(int i=0;i<t.length();i++){
            char key=t.charAt(i);
            s2.put(key,s2.getOrDefault(key,0)+1);
        }
        if(s1.equals(s2)){
            return true;
        }
        else{
            return false;
        }
    }
}
