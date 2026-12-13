class Solution {
    public int majorityElement(int[] nums) {
        int majorityElement=nums[0];
        int lead=1;
        for(int i=1; i<nums.length; i++){
            if(majorityElement==nums[i]){
                lead++;
            }
            else if(lead>0){
                lead--;
            }
            else{
                majorityElement=nums[i];
            }
        }
        return majorityElement;
    }
}