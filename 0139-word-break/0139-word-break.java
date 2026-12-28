class Solution {
    int n = 0;

    public boolean Recursion(int index, String s,
                            HashSet<String> set, int[] dp) {

        if(index == n) {
            return true;
        }

        if(dp[index] != -1) {
            return dp[index] == 1;
        }

        for(int i = index; i < n; i++) {

            String word = s.substring(index, i+1);

            if(set.contains(word)) {

                if(Recursion(i+1, s, set, dp)) {
                    dp[index] = 1;
                    return true;
                }
            }
        }

        dp[index] = 0;
        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {

        n = s.length();

        HashSet<String> set = new HashSet<>(wordDict);

        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        return Recursion(0, s, set, dp);
    }
}