class Solution {
    public int check(int i, int j, String s,int dp[][]){
        if(i>j){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
            return dp[i][j]= check(i+1,j-1,s,dp);
        }
        return dp[i][j]=0;
    }
    public int countSubstrings(String s) {
        int n=s.length();
       int[][] dp=new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                dp[i][j]=-1;
            }
        }
        int count=0;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(check(i,j,s,dp)==1){
                    count++;
                }
            }
        }
        return count;
    }
}