package ua.edu.kibit;

import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        Athlete athlete1 = new Athlete("Кіра", "Коваль", 65.5, new Date(15, 12, 2002));

        TrainingLog log1 = new TrainingLog("Підготовка до напівмарафону", Sport.RUNNING, athlete1);

        log1.addWorkout(new Workout(5, 20, new Date(1, 1, 2026)));
        log1.addWorkout(new Workout(1, 33, new Date(1, 2, 2026)));
        log1.addWorkout(new Workout(10, 55, new Date(4, 11, 2026)));
        log1.addWorkout(new Workout(7, 26, new Date(15, 8, 2026)));

        TrainingLog log2 = new TrainingLog();

        log2.setTitle("Тренування з бігу");
        log2.setSport(Sport.RUNNING);

        log2.getAthlete().setName("Денис");
        log2.getAthlete().setSurname("Шевченко");
        log2.getAthlete().setWeightKg(80.5);
        log2.getAthlete().getBirthdate().setDay(15);
        log2.getAthlete().getBirthdate().setMonth(12);
        log2.getAthlete().getBirthdate().setYear(2002);

        log2.addWorkout(new Workout(2, 45, new Date(1, 3, 2026)));
        log2.addWorkout(new Workout(9, 39, new Date(6, 12, 2026)));
        log2.addWorkout(new Workout(3, 66, new Date(6, 7, 2026)));
        log2.addWorkout(new Workout(8, 18, new Date(22, 11, 2026)));

        TrainingLog log3 = new TrainingLog();

        System.out.println("\n Перший щоденник: ");
        System.out.println(log1);
        log1.printShortInto();

        System.out.println("\n Другий щоденник: ");
        System.out.println(log2);
        log2.printShortInto();

        System.out.println("\n Третій щоденник: ");
        System.out.println(log3);
        log3.printShortInto();

        System.out.println("\n Ім'я: " + log1.getAthlete().getSurname());
        System.out.println("Прізвище: " + log1.getAthlete().getSurname());
        System.out.println("Вага: " + log1.getAthlete().getWeightKg());
        System.out.println("День народження: " + log1.getAthlete().getBirthdate().getMonth());
        System.out.println("Місяць народження: " + log1.getAthlete().getBirthdate().getMonth());
        System.out.println("Рік народження: " + log1.getAthlete().getBirthdate().getYear());
        System.out.println("Кількість тренувань: " + log1.getWorkouts().size());

        log1.getAthlete().setName("Валерія");
        log1.getAthlete().setSurname("Ткаченко");
        log1.getAthlete().setWeightKg(58.1);
        log1.getAthlete().getBirthdate().setDay(5);
        log1.getAthlete().getBirthdate().setMonth(2);
        log1.getAthlete().getBirthdate().setYear(2001);

        Date date = new Date(2, 4, 2024);
        Athlete athlete = new Athlete();
        athlete.setWeightKg(10);
        System.out.println("Змінена вага: " + athlete.getWeightKg());

        Workout longest = log1.findLongestWorkout();

        if (longest != null) {
            System.out.println("Найдовше тренування: " + longest.getDistanceKm());
        } else {
            System.out.println("Тренувань немає");
        }

        Workout empty = log3.findLongestWorkout();

        if (empty == null) {
            System.out.println("Тренувань немає");
        }

        Workout w = new WarmupWorkout(12, 75, new Date(7, 3, 2026), 3);

        System.out.println("\n Змінна батьківського типу:");
        System.out.println(w.getCountedDistance());
        System.out.println(w);

        System.out.println("\n Сеттери");

        WarmupWorkout warmupWorkout = new WarmupWorkout();
        warmupWorkout.setWarmupKm(3);

        IntervalWorkout intervalWorkout = new IntervalWorkout();
        intervalWorkout.setRestKm(2);

        System.out.println("\n пошук найкращого елементу");

        Workout longestWorkout = log1.findLongestWorkout();

        if (longest == null) {
            System.out.println("Тренувань немає");
        } else {
            System.out.println(longestWorkout);
            System.out.println("Найдовша відстань: " + longestWorkout.getCountedDistance() + "км");
        }
    }
        }

