class Solution {
    int[][] t;

    public boolean solve(String s, int i, int j) {
        if(i >= j) {
            return true;
        }

        if(t[i][j] != -1) {
            return t[i][j] == 1;
        }

        if(s.charAt(i) == s.charAt(j)) {
            if(solve(s, i+1, j-1)) {
                t[i][j] = 1;
                return true;
            }
        }

        t[i][j] = 0;
        return false;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        t = new int[n][n];

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                t[i][j] = -1;
            }
        }

        int maxLen = 0;
        int sp = 0;

        for(int i=0; i<n; i++) {
            for(int j=i; j<n; j++) {
                if(solve(s, i, j)) {
                    if(j-i+1 > maxLen) {
                        maxLen = j-i+1;
                        sp = i;
                    }
                }
            }
        }

        return s.substring(sp, sp+maxLen);
    }
}