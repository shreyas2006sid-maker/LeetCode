class Solution {
    public void sortColors(int[] arr) {
        int l=0;
        int mid=0;
        int r=arr.length-1;
        
        while(mid<=r){
            if(arr[mid]==0){
                int temp = arr[l];
                arr[l] = arr[mid];
                arr[mid] = temp;
                l++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else if(arr[mid]==2){
                int temp=arr[mid];
                arr[mid]=arr[r];
                arr[r]=temp;
                r--;
            }
        }
        
    }
}