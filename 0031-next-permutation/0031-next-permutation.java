class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int gola=-1;
        for(int i=n-1; i>0; i--){
            if(nums[i]>nums[i-1]){
                gola=i-1;
                break;
            }
        }
        if(gola!=-1){
        int justGreater=-1;
        for(int j=n-1; j>=gola+1; j--){
            if(nums[j]>nums[gola]){
                justGreater=j;
                break;
            }
        }
        int temp=nums[gola];
        nums[gola]=nums[justGreater];
        nums[justGreater]=temp;
        }
        int left=gola+1;
        int right=n-1;
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}