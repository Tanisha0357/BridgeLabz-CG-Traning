public class Capg4{
    public static void main(String[] args) {
        int hour = 3;
        int minute = 30;
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Hand Angle at "+hour+":"+minute+" is: " + angle + " degrees");
    }
}