class Solution {
    public int missingNumber(int[] nums) {
        int XOR=0;
        for(int i=0; i<nums.length; i++){
            XOR=XOR^i;
            XOR=XOR^nums[i];
        }
        return XOR^nums.length;
    }
}