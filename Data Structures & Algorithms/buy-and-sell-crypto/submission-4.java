class Solution {
    public int maxProfit(int[] prices) {
        int l = 0, r = 1, rs = 0;
        while(r < prices.length) {
         

            if(prices[l] < prices[r]) {
                   int p = prices[r] - prices[l];
                   rs = Math.max(rs, p);

            } else {
                l = r;
            }

            r++;
        }

        return rs;
    }
}
