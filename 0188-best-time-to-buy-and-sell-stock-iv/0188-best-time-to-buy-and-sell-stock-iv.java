class Solution {
    public static int rec(int i, int buy, int[] prices,int n, int[][][] dp, int txn, int k){
        if(txn==k|| i==n){
            return 0;
        }
        if(dp[i][buy][txn]!=-1){
            return dp[i][buy][txn];
        }
        int ans=0;
        if(buy==0){
            int Take= -prices[i]+rec(i+1, 1, prices, n, dp, txn, k);
            int notTake=rec(i+1, 0, prices,n, dp,txn,k);
            ans=Math.max(Take,notTake);
        }
        else{
            int Sell=prices[i]+rec(i+1, 0,prices, n, dp, txn+1, k);
            int notSell=rec(i+1, 1,prices, n, dp, txn, k);
            ans=Math.max(Sell, notSell);
        }
        dp[i][buy][txn]=ans;
        return ans;
    }
    public int maxProfit(int k, int[] prices) {
         int n=prices.length;
        int txn=0;
        int dp[][][]=new int[n][2][k];
        for(int x=0; x<prices.length; x++){
            for(int j=0; j<2; j++){
                for(int l=0; l<k; l++){
                    dp[x][j][l]=-1;
                }
            }
        }
      return  rec(0,0, prices, n,dp,txn,k);
    }
}
    
