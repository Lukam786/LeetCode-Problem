class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0; i<strs.length; i++){
            String L=strs[i];
            char[] charArray=L.toCharArray();
            Arrays.sort(charArray);
            String M=new String(charArray);
            if(map.containsKey(M)){
                map.get(M).add(L);
            }
            else{
                map.put(M,new ArrayList<String>());
                map.get(M).add(L);
            }
        }
        for(List<String>T:map.values()){
            result.add(T);
        }
        return result;
    }
}