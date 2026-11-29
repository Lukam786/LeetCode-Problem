
class Solution {

    public List<String> helper(int open, int close, int n,
                               Map<String, List<String>> memo) {

        String key = open + "," + close;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        List<String> ans = new ArrayList<>();

        if (open == n && close == n) {
            ans.add("");
            memo.put(key, ans);
            return ans;
        }

        if (open < n) {
            List<String> result = helper(open + 1, close, n, memo);

            for (String str : result) {
                ans.add("(" + str);
            }
        }

        if (close < open) {
            List<String> result = helper(open, close + 1, n, memo);

            for (String str : result) {
                ans.add(")" + str);
            }
        }

        memo.put(key, ans);

        return ans;
    }

    public List<String> generateParenthesis(int n) {

        Map<String, List<String>> memo = new HashMap<>();

        return helper(0, 0, n, memo);
    }
}
