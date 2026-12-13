//Lookman
class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int maxWater=0;
        while(left<right){
         int ht=Math.min(height[left],height[right]);
         int width=right-left;
        int waterLevel=ht*width;
          maxWater=Math.max(waterLevel,maxWater);
         if(height[left]<height[right]){
            left++;
         }
         else{
            right--;
         }
        }
        return maxWater;
    }
}