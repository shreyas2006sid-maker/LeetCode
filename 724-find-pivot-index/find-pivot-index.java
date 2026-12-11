class Solution {
    int[] prefix;
    public int pivotIndex(int[] nums) {
        int t=0;
        for(int i=0;i<nums.length;i++){
            t+=nums[i];
        }        
        int leftsum=0;
        for(int i=0;i<nums.length;i++){
            if(leftsum==t-leftsum-nums[i]){
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}