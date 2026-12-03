class Solution {
    public static int profit(int[] prices,int index, int buy, int n,int dp[][]){
        if(index==n){
            return 0;
        }
        if(dp[index][buy]!=-1){
            return dp[index][buy];
        }
        if(buy==1){
            int take=-prices[index]+profit(prices, index+1,0, n, dp);
            int nottake=profit(prices,index+1,1,n, dp);
            return dp[index][buy]=Math.max(take,nottake);
        }
        else{
            int sell=prices[index]+profit(prices,index+1, 1, n, dp);
            int notsell=profit(prices, index+1, 0, n, dp);
            return dp[index][buy]=Math.max(sell, notsell);
        }
    }
    public int maxProfit(int[] prices) {
        int n=prices.length; 
        int dp[][]=new int[n][2];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j]=-1;
            }
        }
     return   profit(prices,0,1,n,dp);
    }
}