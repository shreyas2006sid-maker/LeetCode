class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1;
        int r=-1;
        for(int num:nums){
            r=Math.max(r,num);
        }
        
        while(l<r){
            int mid=l+(r-l)/2;
            int sum=cal(nums,mid);
            if(sum<=threshold){
                
                r=mid;
            }
            else{
                l=mid+1;
            }

        }
        return l;
       
    }
    private int cal(int[] nums,int mid){
            int sum=0;
            for(int num:nums){
                sum+=(int)(Math.ceil((double)num/mid));
            }
            return sum;
        }
}