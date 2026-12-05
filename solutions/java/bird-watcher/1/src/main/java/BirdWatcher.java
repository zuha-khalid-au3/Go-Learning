
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        return birdsPerDay;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
       birdsPerDay[birdsPerDay.length - 1] ++;
    }

    public boolean hasDayWithoutBirds() {
        for (int birds : birdsPerDay) {
        if (birds == 0) {
            return true;
        }
    }
    return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        int limit = Math.min(numberOfDays, birdsPerDay.length);

        for (int i = 0; i < limit; i++) {
            sum += birdsPerDay[i];
        }
        return sum;

    }

    public int getBusyDays() {
        int busyDaysCount = 0;
    
    for (int birds : birdsPerDay) {
        if (birds >= 5) {
            busyDaysCount++;
        }
    }
    
    return busyDaysCount;
    }
}
