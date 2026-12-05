class Solution {
    public static int rec(int i, int j, int[] nums1, int[] nums2, int[][] dp){
        if(i == nums1.length || j == nums2.length){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(nums1[i]==nums2[j]){
            dp[i][j]= 1+rec(i+1,j+1,nums1,nums2,dp);
            return dp[i][j];
        }
        else{
            int ans1=rec(i+1, j, nums1, nums2,dp);
            int ans2=rec(i, j+1, nums1, nums2,dp);
            dp[i][j]=Math.max(ans1, ans2);
            return dp[i][j];
        }
    }
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        int dp[][]=new int[n+1][m+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j]=-1;
            }
        }
       return rec(0,0,nums1, nums2, dp);
    }
}