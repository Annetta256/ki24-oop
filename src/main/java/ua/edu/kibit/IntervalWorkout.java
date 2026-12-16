package ua.edu.kibit;

public class IntervalWorkout extends Workout {

    private double restKm;

    public IntervalWorkout() {
        super();
        restKm = 0;
    }

    public IntervalWorkout(double distanceKm, int durationMinutes, Date birthDate, double restKm) {
        super(distanceKm, durationMinutes, birthDate);
        this.restKm = restKm;
    }

    public double getRestKm() {
        return restKm;
    }

    public void setRestKm(double restKm) {
        if (restKm >= 0) {
            this.restKm = restKm;
        } else {
            System.out.println("Неправильна відстань: " + restKm);
        }
    }

    @Override
    public double getCountedDistance() {
        return super.getCountedDistance() - restKm;
    }

    @Override
    public String toString() {
        return super.toString() + "інтервальне, відпочинок" + String.format("%.2f", restKm) + "км";
    }
}
