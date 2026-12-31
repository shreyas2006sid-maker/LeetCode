class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int l=matrix[0][0];
        int r=matrix[matrix.length-1][matrix.length-1];
        int c=0;
        while(l<r){
            int mid=l+(r-l)/2;
            int val=count(matrix,mid);
            if(val<k){
                l=mid+1;
            }
            else{
                r=mid;
            }

        }   
        return l;
    }
    public int count(int[][] mat,int mid){
        int i=0;
        int j=mat.length-1;
        int c=0;
        while(j>=0 && i<mat.length){
            if(mat[i][j]<=mid){
                c+=j+1;
                i++;
            }
            else{
                j--;
            }
        }
        return c;
    }
}