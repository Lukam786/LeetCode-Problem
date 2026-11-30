class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();

        for(int i=0; i<arr.length; i++){
            int num=arr[i];
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
        }
        for(int nums:  map.keySet()){
            if(set.contains(map.get(nums))){
                return false;
            }
            else{
                set.add(map.get(nums));
            }
        }
        return true;
    }
}