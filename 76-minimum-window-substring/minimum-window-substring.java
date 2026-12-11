class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        int[] freq=new int[128];
        for(char i:t.toCharArray()){
            freq[i]++;
        }
        int j=0;
        int minlen=Integer.MAX_VALUE;
        int count=t.length();
        int start=0;

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(freq[c]>0){
                count--;
            }
            freq[c]--;
            while(count==0){
                if(i-j+1<minlen){
                    minlen=i-j+1;
                    start=j;
                }
                char left=s.charAt(j);
                freq[left]++;
                if(freq[left]>0){
                    count++;
                }
                j++;
            }
        }

        return minlen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minlen);
        
    }
}