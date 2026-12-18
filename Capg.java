public class Capg{
    public static void main(String[] args) {
        double income = 1400000;
        double tax = 0;
        if(income<=300000) {
            tax += 0;
        }
        if(income>300000) {
            tax += (Math.min(income,700000)-300000)*0.05;
        }
        if(income>700000){
            tax += (Math.min(income,1200000)-700000)*0.10;
        }
        if(income>1200000){
            tax += (income-1200000)*0.15;
        }
        double cess = tax*0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;
        System.out.println("base tax: " + tax);
        System.out.println("Cess: " + cess);
        System.out.println("Total Tax: " + totalTax);
        System.out.println("Net take home: " + netIncome);

    }
}