class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int l=1;
        int r=0;
        for(int q:quantities){
            r=Math.max(r,q);
        }
        while(l<r){
            int mid=l+(r-l)/2;
            int s=0;
            for(int q:quantities){
                s+=(q+mid-1)/mid;

            }
            if(s<=n){
                r=mid;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
}