class Solution {
    public boolean validPalindrome(String s1) {
     
        int l=0;
        int r=s1.length()-1;
        while(l<r){
            if(s1.charAt(l)!=s1.charAt(r)){
                return check(s1,l+1,r)||check(s1,l,r-1);
            }
            l++;
            r--;
        }
        return true;
    }
    public static boolean check(String s1,int l,int r){
        while(l<r){
            if(s1.charAt(l)!=s1.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}