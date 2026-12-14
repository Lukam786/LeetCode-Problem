class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int largest=0;
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int count=1;
                for(int curr=num; set.contains(curr+1); curr++){
                    count++;
                }
                largest=Math.max(largest,count);
            }
        }
        return largest;
    }
}