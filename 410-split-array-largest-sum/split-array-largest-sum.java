class Solution {
    public int splitArray(int[] nums, int k) {
        int l=0;
        int  r=0;
        for(int num:nums){
            l=Math.max(l,num);
            r+=num;
        }
        
        while(l<r){
            int m=l+(r-l)/2;
           
            if(cal(nums,k,m)){
                
                r=m;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
    public boolean cal(int[] nums,int k,int m){
        int s=0;
        int c=1;
        for(int num:nums){
            
            if(s+num>m){
                c++;
                s=0;
            }
            s+=num;
            if(c>k)return false;
        }
        return true;
    }
}