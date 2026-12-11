class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        
        Map<String,List<String>> map=new HashMap<>();

        for(String s:strs){
            char[] letters=s.toCharArray();
            Arrays.sort(letters);
            String key=new String(letters);

            map.computeIfAbsent(key,k->new ArrayList<>()).add(s);


        }
        return new ArrayList<>(map.values());
        
    }
}