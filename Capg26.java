// 11. Bank Deposit Batch Multi-Rule Filter With Early Abort
// Scenario
// Auditor Rekha checks a deposit log ([500, 0, 1200, 99999, 300], where 0 = canceled slip to skip and 99999 = emergency freeze code). Skip canceled 0 slips cleanly, and halt the entire audit immediately if emergency code 99999 shows up.
// Print every counted slip, skipped canceled slips, freeze warning, and total valid cash audited before the freeze.
// 1. Canceled Skip: Skip 0 entries cleanly.
// 2. Emergency Halt: Stop processing completely upon seeing 99999.
// Problem Requirement
// Process deposit amounts while skipping 0 entries and aborting completely on sentinel 99999.
// Sample Input


// Deposits (Rs): [500, 0, 1200, 99999, 300]
// Sample Output



// Skipped canceled slip
// Emergency freeze triggered!
// Audited Valid Total: Rs 1700


import java.util.Scanner;

public class Capg26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter deposit amount: ");
            int amount = sc.nextInt();
            // Skip canceled slip
            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            // Stop audit immediately
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            // Count valid deposit
            System.out.println("Counted slip: Rs " + amount);
            total = total + amount;
        }
        System.out.println("Audited Valid Total: Rs " + total);
        sc.close();
    }
}
