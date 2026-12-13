package ua.edu.kibit;

public class Workout {
    private double distanceKm;
    private int durationMinutes;
    private Date birthDate;

    public Workout() {
        distanceKm = 0;
        durationMinutes = 0;
        birthDate = new Date();
    }

    public Workout(double distanceKm, int durationMinutes, Date birthDate) {
        this.distanceKm = distanceKm;
        this.durationMinutes = durationMinutes;
        this.birthDate = birthDate;
    }

    public Workout(double distanceKm, int durationMinutes) {
        this.distanceKm = distanceKm;
        this.durationMinutes = durationMinutes;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setDistanceKm(double distanceKm) {
        if(distanceKm > 0) {
            this.distanceKm = distanceKm;
        } else {
            System.out.println("Некоректна відстань: " + distanceKm);
        }
    }

    public void setDurationMinutes(int durationMinutes) {
        if(durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        } else {
            System.out.println("Некоректна тривалість: " + durationMinutes);
        }
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public double getCountedDistance() {
        return distanceKm;
    }

    @Override
    public String toString() {
        return String.format("Відстань: %.2f км, тривалість: %d, найкраща відстань: %.2f км, дата: %s",
                distanceKm, durationMinutes, getCountedDistance(), birthDate);
    }
}
