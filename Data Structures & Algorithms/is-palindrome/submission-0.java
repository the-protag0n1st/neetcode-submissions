class Solution {
    public boolean isPalindrome(String s) {
        String ss="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                ss+=s.charAt(i);
            }
        }
        String rev= new StringBuilder(ss).reverse().toString();
        if(ss.toLowerCase().equals(rev.toLowerCase())){
            return true;
        }
        return false;
    }
}
