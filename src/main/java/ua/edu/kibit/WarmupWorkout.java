package ua.edu.kibit;

public class WarmupWorkout extends Workout {

    private double warmupKm;

    public WarmupWorkout(double distanceKm, int durationMinutes, double warmupKm) {
        super(distanceKm, durationMinutes);
        this.warmupKm = warmupKm;
    }

    public WarmupWorkout() {
        super();
        warmupKm = 0;
    }

    public WarmupWorkout(int i, int i1, Date date, int i2) {
    }

    public double getWarmupKm() {
        return warmupKm;
    }

    public void setWarmupKm(double warmupKm) {
        if (warmupKm >= 0) {
            this.warmupKm = warmupKm;
        } else {
            System.out.println("Неправильна відстань: " + warmupKm);
        }
    }

    @Override
     public double getCountedDistance() {
        return super.getCountedDistance() - warmupKm;
    }

    @Override
    public String toString() {
        return super.toString() + "з розминкою й заминкою" + String.format("%.2f", warmupKm) + "км";
    }
}
