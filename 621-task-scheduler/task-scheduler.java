class Solution {
    public int leastInterval(char[] tasks, int n) {
       
        Map<Character,Integer> map=new HashMap<>();
        int maxcount=0;
        int max=Integer.MIN_VALUE;
        for(char i:tasks){
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)>max){
                max=map.get(i);
                maxcount=1;

            }
            else if(map.get(i)==max){
                maxcount++;
            }
        }
        return Math.max(tasks.length,(n+1)*(max-1)+maxcount);
        
    }
}