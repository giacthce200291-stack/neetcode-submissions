class Solution {
    public int maxProfit(int[] prices) {
        int rs =0;
        for(int i = 0; i < prices.length; i++) {
            for(int j= i + 1; j < prices.length; j++) {
                rs = Math.max(prices[j] - prices[i], rs);
            }
        }


        return rs;
    }
}
