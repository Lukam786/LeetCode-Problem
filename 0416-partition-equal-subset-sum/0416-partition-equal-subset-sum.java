
class Solution {

    public boolean helper(int[][] memo, int[] nums, int n, int sum) {

        if (n == 0) {
            if (sum == 0)
                return true;
            else
                return false;
        }

        if (memo[n][sum] != -1)
            return memo[n][sum] == 1;

        boolean res;

        // Include + Exclude
        if (sum >= nums[n - 1]) {

            res = helper(memo, nums, n - 1, sum - nums[n - 1])
                  || helper(memo, nums, n - 1, sum);

        } else {

            res = helper(memo, nums, n - 1, sum);
        }

        memo[n][sum] = res ? 1 : 0;

        return res;
    }

    public boolean canPartition(int[] nums) {

        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        if (total % 2 != 0)
            return false;

        int target = total / 2;

        int[][] memo = new int[nums.length + 1][target + 1];

        for (int i = 0; i <= nums.length; i++) {
            for (int j = 0; j <= target; j++) {
                memo[i][j] = -1;
            }
        }

        return helper(memo, nums, nums.length, target);
    }
}
