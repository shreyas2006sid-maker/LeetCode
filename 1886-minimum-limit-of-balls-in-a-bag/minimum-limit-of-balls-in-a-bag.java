class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int l=1;
        int r=0;
        for(int num:nums){
            r=Math.max(r,num);
        }
        while(l<r){
            int mid=l+(r-l)/2;
            long s=0;
            for(int num:nums){
                s+=(num-1)/mid;
            }
            if(s<=maxOperations){
                r=mid;
            }
            else{
                l=mid+1;
            }
           



        }
        return l;

    }
}