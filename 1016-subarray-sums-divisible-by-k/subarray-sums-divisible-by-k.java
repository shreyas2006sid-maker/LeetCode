class Solution {
    public int subarraysDivByK(int[] nums, int k) {
     int[] ans=new int[k];
     ans[0]=1;
     int res=0;
     int rem=0;
     for(int i=0;i<nums.length;i++){
        rem= ((rem + nums[i]) % k + k) % k;
        res+=ans[rem];
        ans[rem]++;
     }   
     return res;
    }
}