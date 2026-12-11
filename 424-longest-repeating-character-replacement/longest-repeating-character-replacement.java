class Solution {
    public int characterReplacement(String s, int k) {
        int j=0;
        int ans=0;
        int maxocc=0;
        int[] occ=new int[26];
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            maxocc=Math.max(maxocc,++occ[s.charAt(i)-'A']);
            if((i-j+1)-maxocc>k){
                occ[s.charAt(j)-'A']--;
                j++;
            }
            ans=Math.max(ans,i-j+1);
        }
        return ans;
    }
}