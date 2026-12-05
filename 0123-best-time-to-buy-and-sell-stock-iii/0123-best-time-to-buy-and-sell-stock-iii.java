class Solution {
    public static int rec(int i, int[] prices, int buyStatus, int txn, int[][][] dp){
        if(txn==2|| i==prices.length){
            return 0;
        }
        int ans=0;
        if(dp[i][buyStatus][txn]!=-1){
            return dp[i][buyStatus][txn];
        }
        if(buyStatus==0){
            int Take= -prices[i]+rec(i+1, prices, 1, txn, dp);
            int notTake=rec(i+1, prices, 0, txn, dp);
            ans=Math.max(Take, notTake);
        }
        else{
            int sell=prices[i]+rec(i+1, prices, 0, txn+1, dp);
            int notSell=rec(i+1, prices, 1, txn, dp);
            ans=Math.max(sell, notSell);
        }
        dp[i][buyStatus][txn]=ans;
        return ans;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int i=0;
        int buyStatus=0;
        int txn=0;
        int dp[][][]=new int[n][2][2];
        for(int x=0; x<prices.length; x++){
            for(int j=0; j<2; j++){
                for(int k=0; k<2; k++){
                    dp[x][j][k]=-1;
                }
            }
        }
      return  rec(i, prices, buyStatus, txn, dp);
    }
}