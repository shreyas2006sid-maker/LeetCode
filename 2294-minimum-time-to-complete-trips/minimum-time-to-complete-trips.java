class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long l=1;
        long min=0;
        for(int t:time){
            min=Math.max(min,t);
        }
        long r=min*totalTrips;
        while(l<r){
            long mid=l+(r-l)/2;
            long s=0;
            for(int t:time){
                s+=mid/t;
            }
            if(s>=totalTrips){
                r=mid;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
}