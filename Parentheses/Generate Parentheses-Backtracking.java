// Leetcode 22

class Solution {
    private void helper(int open, int close, List<String> ls, StringBuilder sb) {

        if (open == 0 && close == 0) {
            ls.add(sb.toString());
            return;
        }

        // Choose '('
        if (open > 0) {
            sb.append("(");
            helper(open - 1, close, ls, sb);
            sb.deleteCharAt(sb.length() - 1);   // backtrack
        }

        // Choose ')'
        if (close > open) {
            sb.append(")");
            helper(open, close - 1, ls, sb);
            sb.deleteCharAt(sb.length() - 1);   // backtrack
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> ls = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        helper(n, n, ls, sb);

        return ls;
    }
}
