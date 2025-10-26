package leetcode;

public class BuyAndSellAtProfit {

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};
        int maxProfitOnFutureDay = profitBuyAndSellOnFutureDayForProfit(prices);
        System.out.println("Maximum profit: " + maxProfitOnFutureDay);

        int maxProfit = maxProfitOnEachDayButSellBeforeBuy(prices);
        System.out.println("Maximum profit: " + maxProfit);

    }

    public static int profitBuyAndSellOnFutureDayForProfit(int[] prices){
        if(prices.length == 1) return 0;
        int profit = 0;

        int left = 0;
        for(int right = 1; right<prices.length;right++){
            if(prices[right] > prices[left]){
                profit = Math.max(profit, prices[right] - prices[left]);
            }else{
                left = right;
            }
        }
        return profit;
    }

    public static int maxProfitOnEachDayButSellBeforeBuy(int[] prices) {
        int maxProfit = 0;
        for(int i =1; i< prices.length;i++){
            if(prices[i-1] < prices[i]){
                maxProfit = maxProfit + (prices[i] - prices[i-1]);
            }
        }
        return maxProfit;
    }
}

