// 8. Number Line Longest Consecutive Run Spotter
// Scenario
// Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
// Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
// 1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
// 2. Output: Print longest consecutive whole-number sequence length.
// Problem Requirement
// Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
// Sample Input


// Badge Numbers: [100, 4, 200, 1, 3, 2]
// Sample Output


// Longest Consecutive Run Length: 4


import java.util.Arrays;
import java.util.Scanner;
public class Capg23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter badge numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int count = 1;
        int longest = 1;
        for (int i = 1; i < n; i++) {

            if (arr[i] == arr[i - 1]) {
                continue;
            }
            if (arr[i] == arr[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }
            if (count > longest) {
                longest = count;
            }
        }
        if (n == 0) {
            longest = 0;
        }
        System.out.println("Longest Consecutive Run Length: " + longest);

    }
}
