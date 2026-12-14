class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int circle=-1;
        for(int i=n-1; i>0; i--){
            if(nums[i]>nums[i-1]){
                circle=i-1;
                break;
            }
        }
        if(circle!=-1){
            int justGreater=-1;
            for(int j=n-1; j>=circle+1; j--){
                if(nums[j]>nums[circle]){
                    justGreater=j;
                    break;
                }
            }
            int temp=nums[circle];
            nums[circle]=nums[justGreater];
            nums[justGreater]=temp;
        }
        int left=circle+1;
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