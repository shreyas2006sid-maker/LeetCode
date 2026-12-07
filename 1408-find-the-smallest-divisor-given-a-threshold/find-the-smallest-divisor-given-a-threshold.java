class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1;
        int r=-1;
        for(int num:nums){
            r=Math.max(r,num);
        }
        int res=r;
        while(l<=r){
            int mid=l+(r-l)/2;
            int sum=cal(nums,mid);
            if(sum<=threshold){
                res=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }

        }
        return res;
       
    }
    private int cal(int[] nums,int mid){
            int sum=0;
            for(int num:nums){
                sum+=(num+mid-1)/mid;
            }
            return sum;
        }
}