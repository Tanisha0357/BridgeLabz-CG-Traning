public class Capg3{
    public static void main(String[] args) {
        int day = 28;
        int month = 2;
        int year = 2024;
        int dayinmonth = 0;
        if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12){
            dayinmonth = 31;
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11){
            dayinmonth = 30;
        }
        else if(month == 2){
            if(year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)){
                dayinmonth = 29;
            }
            else{
                dayinmonth = 28;
            }
        }
        if(day < dayinmonth){
            day++;
        }else{
            day = 1;
            month++;
            if(month>12){
                month = 1;
                year++;
            }
        }
        System.out.println("Next Date is: " + day + "/" + month + "/" + year);
    }
}