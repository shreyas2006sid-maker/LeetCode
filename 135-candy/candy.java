class Solution {
    public int candy(int[] ratings) {
        int[] candi=new int[ratings.length];
        Arrays.fill(candi,1);
        for(int i=0;i<ratings.length-1;i++){
            if(ratings[i+1]>ratings[i]){
                candi[i+1]=candi[i]+1;
            }

        }
        for(int i=ratings.length-2;i>=0;i--){
            if(ratings[i]>ratings[i+1]){
                candi[i]=Math.max(candi[i],candi[i+1]+1);
            }
        }
        int s=0;
        for(int i=0;i<candi.length;i++){
            s+=candi[i];
        }
        System.gc();
        return s;
    }
}