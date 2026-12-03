class Solution {
    public int maxProfit(int[] prices) {
        int rs = 0;
        for(int i = 0; i < prices.length; i++) {
            int buy = prices[i];
            for(int j = i + 1; j < prices.length; j++) {
                int sell = prices[j];
                rs = Math.max(rs, sell - buy);
            }
        }
        return rs;
    }
}
