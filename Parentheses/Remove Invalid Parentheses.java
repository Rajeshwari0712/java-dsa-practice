// LEETCODE 301

class Solution {

    private boolean valid(String s) {

        int open = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                open++;
            }
            else if (s.charAt(i) == ')') {

                if (open == 0)
                    return false;

                open--;
            }
        }

        return open == 0;
    }

    public List<String> removeInvalidParentheses(String s) {

        List<String> res = new ArrayList<>();

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.offer(s);
        visited.add(s);

        boolean found = false;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                String curr = q.poll();

                if (valid(curr)) {
                    res.add(curr);
                    found = true;
                    continue;
                }

                if (found)
                    continue;

                for (int j = 0; j < curr.length(); j++) {

                    // Only remove parentheses
                    if (curr.charAt(j) != '(' &&
                        curr.charAt(j) != ')') {
                        continue;
                    }

                    // Skip duplicate removals
                    if (j > 0 &&
                        curr.charAt(j) == curr.charAt(j - 1)) {
                        continue;
                    }

                    String next =
                        curr.substring(0, j) +
                        curr.substring(j + 1);

                    if (visited.add(next)) {
                        q.offer(next);
                    }
                }
            }

            if (found)
                break;
        }

        return res;
    }
}
/*
Here the contraint is less so what we do the bfs search we try to remove minimal braces and for one particular removal we get a valid string we stop at that step 
and check the valid strings with that minimal removals. At each level in bfs we have the strings with same no.of removals.This is the idea i would never come up with :)
  */
