
class Solution {
    public int[] searchRange(int[] nums, int target) {
       return new int[]{
        findFirst(nums,target,true),
        findFirst(nums,target,false),
       };
    }

    public int findFirst(int[] nums, int target,boolean asc) {
        int l = 0;
        int r = nums.length - 1;
        int f = -1;
        

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                f=mid;
                
            }
            if(asc){
                if(nums[mid]>=target){
                    r=mid-1;
                }
                else{
                    l=mid+1;
                }
            }
            else{
                if(nums[mid]<=target){
                    l=mid+1;
                }
                else{
                    r=mid-1;
                }
            }
        }
       return f; 
    }
}
