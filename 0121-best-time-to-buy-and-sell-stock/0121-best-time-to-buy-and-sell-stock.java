class Solution {
    public int maxProfit(int[] prices) {
        int lowerPrice = prices[0];
        int maxProfit = 0;

        for(int i = 0; i < prices.length; i++){
            if(lowerPrice > prices[i]){
                lowerPrice = prices[i];
            }
            int currProfit = prices[i] - lowerPrice;
            maxProfit = Math.max(currProfit, maxProfit);
        }
        return maxProfit;
    }
}