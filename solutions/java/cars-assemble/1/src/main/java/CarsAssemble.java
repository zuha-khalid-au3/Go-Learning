public class CarsAssemble {

    public double productionRatePerHour(int speed) {
         double efficiency;
        if (speed >= 1 && speed <= 4) {
            efficiency = 1.0; 
        } else if (speed >= 5 && speed <= 8) {
            efficiency = 0.9; 
        } else if (speed == 9) {
            efficiency = 0.8; 
        } else if (speed == 10) {
            efficiency = 0.77;
        } else {
            efficiency = 0; 
        }

        double baseProductionRate = speed * 221;
        return baseProductionRate * efficiency;
    }

    public int workingItemsPerMinute(int speed) {
        double productionRatePerHour = productionRatePerHour(speed);
        return (int) (productionRatePerHour / 60);
    }
}
