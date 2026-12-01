package ua.edu.kibit;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class TrainingLog {
    private String title;
    private Sport sport;
    private Athlete athlete;
    private List<Workout> workouts;

    public TrainingLog() {
        title = "Підготовка до напівмарафону";
        sport = Sport.RUNNING;
        athlete = new Athlete();
        workouts = new ArrayList<>();
    }

    public TrainingLog(String title, Sport sport, Athlete athlete) {
        this.title = title;
        this.sport = sport;
        this.athlete = athlete;
        this.workouts = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public Sport getSport() {
        return sport;
    }

    public Athlete getAthlete() {

        return athlete;
    }

    public List<Workout> getWorkouts() {
        return workouts;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSport(Sport sport) {
        this.sport = sport;
    }

    public void setAthlete(Athlete athlete) {
        this.athlete = athlete;
    }

    public void addWorkout(Workout workout) {
        if(workout != null) {
            workouts.add(workout);
        }
    }

    public double getTotalDistance() {
        double totalDistance = 0;

        for (Workout workout : workouts) {
            totalDistance += workout.getDistanceKm();
        }
        return totalDistance;
    }

    public double getAverageSpeed() {
        double totalDistance = 0;
        int totalMinutes = 0;

        for (Workout workout : workouts) {
            totalDistance += workout.getDistanceKm();
            totalMinutes += workout.getDurationMinutes();
        }

        if (totalMinutes == 0) {
            return 0;
        }

        double hours = totalMinutes / 60.0;

        return totalDistance / hours;
    }

    public Workout findLongestWorkout() {
        if (workouts.isEmpty()) {
            return null;
        }

        Workout longest = workouts.get(0);

        for(Workout workout : workouts) {
            if(workout.getDistanceKm() > longest.getDistanceKm()) {
                longest = workout;
            }
        }
        return longest;
    }

    public void printInfo() {
        System.out.println("Назва: " + title);
        System.out.println("Вид спорту: " + sport.getTitle());
        System.out.println("Спортсмен: ");
        athlete.printInfo();
        System.out.println("Тренування: ");
        if(workouts.isEmpty()) {
            System.out.println("Тренувань немає");
        } else {
            for(int i = 0; i < workouts.size(); i++) {
                System.out.println("Кількість тренувань: " + (i + 1));
                workouts.get(i).printInfo();
            }
        }
    }

    public void printShortInto() {
        System.out.println(title + ": " + athlete.getName() + " " + athlete.getSurname() + " " + sport.getTitle() + " "
        + workouts.size() + " " + String.format("%.2f", getTotalDistance()) + " " +
                String.format("%.2f", getAverageSpeed()));
    }
}
