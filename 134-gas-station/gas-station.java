class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total=0;
        int currentgas=0;
        int start=0;

        for(int i=0;i<gas.length;i++){
            int net=gas[i]-cost[i];
            total+=net;
            currentgas+=net;

            if(currentgas<0){
                start=i+1;
                currentgas=0;
            }
        }
        return total>=0?start:-1;
    }
}