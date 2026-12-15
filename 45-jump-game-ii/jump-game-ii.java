class Solution {
    public int jump(int[] nums) {
        int jumps=0,farthest=0,c=0;
        for(int i=0;i<nums.length-1;i++){
            farthest=Math.max(farthest,nums[i]+i);
            if(i==c){
                jumps++;
                c=farthest;
            }
        }
        return jumps;
    }
}