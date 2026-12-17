/*
Debt Collection / Minimum Debt Consolidation

You are given N people and a list of transactions represented by a 2D array debts[][], where each transaction contains:
- debts[i][0]: Person who owes the money.
- debts[i][1]: Person who should receive the money.
- debts[i][2]: Amount of money owed.
Your task is to consolidate the debts by combining transactions wherever possible, such that intermediate debts are eliminated and the total outstanding debt is minimized.

Return the minimum total outstanding debt after consolidation.

Example:
N = 3

debts = {
    {1, 2, 100},
    {2, 3, 60}
}


Initially:
- Person 1 owes Person 2: 100
- Person 2 owes Person 3: 60
After consolidation:
- Person 1 owes Person 2: 40
- Person 1 owes Person 3: 60
Total outstanding debt = 100.
  */

class BeingZero {
    public int minTotalDebt(int N, int[][] debts) {
        int[] balance = new int[N + 1];

        for (int i = 0; i < debts.length; i++) {
            int from = debts[i][0];
            int to = debts[i][1];
            int amount = debts[i][2];

            balance[from] -= amount;
            balance[to] += amount;
        }

        int ans = 0;

        for (int i = 1; i <= N; i++) {
            if (balance[i] > 0) {
                ans += balance[i];
            }
        }

        return ans;
    }
}
