class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int s=0;
        int t=0;
        for(int c:cardPoints){
            t+=c;
        }
        int window=cardPoints.length-k;
        for(int i=0;i<window;i++){
            s+=cardPoints[i];
        }
        int minsum=s;
        for(int i=window;i<cardPoints.length;i++){
            s=s-cardPoints[i-window]+cardPoints[i];
            if(s<minsum){
                minsum=s;
            }
        }
        return t-minsum;
    }
}