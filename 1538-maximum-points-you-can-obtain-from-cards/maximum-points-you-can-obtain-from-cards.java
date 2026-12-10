class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int t=0;
        int s=0;
        int n=cardPoints.length;
        for(int i=0;i<n;i++){
            t+=cardPoints[i];
        }
        int window=n-k;
        for(int i=0;i<n-k;i++){
            s+=cardPoints[i];
        }
        int minsum=s;
        for(int i=window;i<n;i++){
            s=s-cardPoints[i-window]+cardPoints[i];
            if(s<minsum){
                minsum=s;
            }
        }
        return t-minsum;
    }
}