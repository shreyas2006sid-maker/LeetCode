class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
       return atmost(nums,k)-atmost(nums,k-1);
    }
    public static int atmost(int[] nums,int k){
         Map<Integer,Integer> map=new HashMap<>();
        int i=0;
        int j=0;
        int ans=0;
        while(i<nums.length){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            while(map.size()>k){
                map.put(nums[j],map.get(nums[j])-1);
                if(map.get(nums[j])==0){
                    map.remove(nums[j]);
                }
                j++;
                


            }
            ans+=i-j+1;
            i++;
        }
        return ans;
    }
}