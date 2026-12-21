// 5. Three-Factor Loan Approval Risk Tier Screener
// Scenario
// At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
// Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
// 1. Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
// 2. Verdict: Print full decision label.
// Problem Requirement
// Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
// Sample Input


// Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
// Sample Output


// Loan Decision: Approved (Prime 9.0%)

public class Capg5{
    public static void main(String[] args) {
        int score = 780;
        double income = 9000000;
        double debt = 32;
        if(score < 600){
            System.out.println("Loan Rejected");
        }else if(score>=750 && debt <= 40){
            System.out.println("Loan Approved(Prime)");
        }else if(score>=600 && score<750 && debt <= 35 && income >= 4000000){
            System.out.println("Loan Approved(Standard)");
        }else{
            System.out.println("Loan Decision:Manual Review Required");
        }
    }
}