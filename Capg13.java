// 13. Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// 1. Change Owed: Paid amount minus ticket fare.
// 2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input


// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output


// Change Owed: Rs 1363
// 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

public class Capg13{
    public static void main(String[] args) {
        int paid = 2000;
        int fare = 637;
        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        for (int i = 0; i < denominations.length; i++) {
            int count = change / denominations[i];
            if (count > 0) {
                System.out.print(denominations[i] + "x" + count + " | ");
            }
            change = change % denominations[i];
        }
 }
}