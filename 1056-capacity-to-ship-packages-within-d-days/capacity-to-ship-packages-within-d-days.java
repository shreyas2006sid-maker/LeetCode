class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l=0;
        int r=0;
        for(int weight:weights){
            l=Math.max(l,weight);
            r+=weight;
        }
        int res=r;
        while(l<r){
            int mid=l+(r-l)/2;
            int d=col(weights,mid);
            if(d<=days){
                r=mid;
            }
            else{
                l=mid+1;
            }

        }
        return l;

    }
    int col(int[] weights,int mid){
        int days=1;
        int w=0;
        for(int weight:weights){
            if(w+weight<=mid){
                w=w+weight;
            }
            else{
                days++;
                w=weight;
            }
        }
        return days;
    }
}