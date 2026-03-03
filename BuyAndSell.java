public class BuyAndSell {
    static void main() {
       // int[] prices = {7, 1, 5, 3, 6, 4};
        int[] prices = {7,6,4,3,1};
        int profit = calculateProfit(prices);
        System.out.println(profit);
    }


    private static int calculateProfit(int[] prices) {
        int maxProfit = 0, min = Integer.MAX_VALUE;
        for(int i = 0; i < prices.length; i++){
           min = Math.min(min, prices[i]);
           maxProfit = Math.max(maxProfit, prices[i] -min);
        }
        return maxProfit;
    }

}
