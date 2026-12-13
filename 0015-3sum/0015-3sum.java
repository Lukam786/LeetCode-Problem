
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public void twoSum(int[] nums, int target, int i, int j) {

        while(i < j) {

            if(nums[i] + nums[j] > target) {
                j--;
            }
            else if(nums[i] + nums[j] < target) {
                i++;
            }
            else {

                // Remove duplicates from both ends
                while(i < j && nums[i] == nums[i + 1]) {
                    i++;
                }

                while(i < j && nums[j] == nums[j - 1]) {
                    j--;
                }

                // Store the triplet
                result.add(Arrays.asList(-target, nums[i], nums[j]));

                i++;
                j--;
            }
        }
    }

    public List<List<Integer>> threeSum(int[] nums) {

        int n = nums.length;

        if(n < 3) {
            return new ArrayList<>();
        }

        result.clear();

        // Sort the array
        Arrays.sort(nums);

        // Fix one element
        for(int i = 0; i <= n - 3; i++) {

            // Skip duplicate elements
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int n1 = nums[i];
            int target = -n1;

            // Find remaining two elements
            twoSum(nums, target, i + 1, n - 1);
        }

        return result;
    }
}
