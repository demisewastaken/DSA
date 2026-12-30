class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int profit = 0;

        for (int i = 1; i < n; i++) {
            profit = Math.max(profit, profit + prices[i] - prices[i - 1] );
        }

        return profit;
    }

    
}