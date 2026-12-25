// 7. Stock Price Single Buy-Then-Sell Best Profit
// Scenario
// Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
// Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
// 1. Buy Before Sell: Always update minimum price seen strictly up to today.
// 2. Output: Print best profit and buy/sell prices.
// Problem Requirement
// Find the maximum profit from one buy followed by one later sell across 6 daily prices.
// Sample Input


// Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
// Sample Output


// Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)

import java.util.Scanner;
public class Capg22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of trading days: ");
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("At least 2 trading days are required.");
            return;
        }
        int[] prices = new int[n];
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        int minPrice = prices[0];
        int bestProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        for (int i = 1; i < n; i++) {
            int profit = prices[i] - minPrice;
            if (profit > bestProfit) {
                bestProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }
        if (bestProfit == 0) {
            System.out.println("Best Trade Profit: Rs 0");
            System.out.println("No profitable trade is possible.");
        } else {
            System.out.println("Best Trade Profit: Rs " + bestProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        }
    }
}
