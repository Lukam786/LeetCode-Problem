class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength=Integer.MAX_VALUE;
        int sum=0;
        int i=0;
        for(int j=0; j<nums.length; j++){
            sum+=nums[j];
            while(sum>=target){
                minLength=Math.min(minLength,j-i+1);
                sum-=nums[i];
                i++;
            }
        }
        if(minLength!=Integer.MAX_VALUE){
            return minLength;
        }
        else{
            return 0;
        }
    }
}