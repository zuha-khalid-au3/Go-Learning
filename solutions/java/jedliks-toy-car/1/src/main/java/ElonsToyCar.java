public class ElonsToyCar {
    public int METERS =0;
    public int PERCENTAGE =100;
    public static ElonsToyCar buy() {
        return new ElonsToyCar();
    }

    public String distanceDisplay() {
       return "Driven " +METERS+ " meters";
    }

    public String batteryDisplay() {
        if(PERCENTAGE == 0){
            return "Battery empty";
        }
        return "Battery at " +PERCENTAGE+ "%";
    }

    public void drive() {
        if(PERCENTAGE > 0){
            METERS+=20;
            PERCENTAGE -=1;
        }
    }
}
