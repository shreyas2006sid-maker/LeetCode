
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
      int[] ans=new int[nums.length+1];
      ans[0]=1;
      int odd=0;
      int res=0;
      for(int i=0;i<nums.length;i++){
       odd+=nums[i]&1;
       if(odd>=k)res+=ans[odd-k];
       ans[odd]++;
      }
      return res;

    }
}