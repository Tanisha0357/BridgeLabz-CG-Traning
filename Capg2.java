public class Capg2 {
    public static void main(String[] args) {
        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;
        double rate = 0;
        if(zone == 'N'){
            rate = 12;
        }
        else if(zone == 'S'){
            rate = 15;
        }
        else if(zone == 'E'){
            rate = 18;
        }
        else if(zone == 'W'){
            rate = 14;
        }
        double baseCost = weight * rate;
        double heavyCharge = 0;
        if(weight > 50){
            heavyCharge = baseCost * 0.10;
        }
        double hazardousCharge = 0;
        if(hazardous){
            hazardousCharge =500;
        }
        double total = baseCost + heavyCharge + hazardousCharge;
        if(priority){
            total*=1.25;
        }
       System.out.println("Zone Base Charge: " + baseCost);
       System.out.println("Heavy Fee: " + heavyCharge);
       System.out.println("Hazardous Escort Fee: " + hazardousCharge);
        System.out.println("Priority Total: " + total);

    }
}