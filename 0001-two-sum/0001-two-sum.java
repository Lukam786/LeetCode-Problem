// practice Lookman
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int ans[]=new int[2];
        for(int i=0; i<nums.length; i++){
            int num=nums[i];
            int rem=target-num;
            if(map.containsKey(rem)){
              ans[1]=map.get(rem);
              ans[0]=i;
            }
            map.put(num,i);
        }
        return ans;
    }
}