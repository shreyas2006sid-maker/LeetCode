class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    int[] res=new int[nums.length-k+1];
    ArrayDeque<Integer> dq=new ArrayDeque<>();
    for(int i=0;i<nums.length;i++){
        while(!dq.isEmpty() && dq.peekFirst()<i-k+1){
            dq.pollFirst();
        }
        while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
            dq.pollLast();
        }
        dq.offerLast(i);
        if(i-k+1>=0){
            res[i-k+1]=nums[dq.peekFirst()];
        }
    }
    return res;

    }
}