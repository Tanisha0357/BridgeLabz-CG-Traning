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