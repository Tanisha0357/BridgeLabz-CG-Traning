// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// Season Choice: Branch cleanly on 'S' vs 'W'.
// Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool

public class SmartThermostat {
    public static void main(String[] args) {
        char season = 'S';
        int temp = 26;
        String mode = "";
        String seasonName = "";
        int targetTemp = 0;
        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 24;
            } 
            else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
                targetTemp = 26;
            } 
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } 
        else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 22;
            } 
            else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            } 
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        }
        System.out.println("Season: " + seasonName +
                " | Temp: " + temp + " C -> Mode: " + mode);
        System.out.println("Recommended Target Temperature: "
                + targetTemp + " C");
    }
}