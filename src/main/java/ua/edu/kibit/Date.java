package ua.edu.kibit;

import static java.lang.String.format;

public class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this();
        setDate(day, month, year);
    }

    public void setDate(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 31) {
            this.day = day;
        } else {
            System.out.println("Некоректний день: " + day);
        }
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        } else {
            System.out.println("Некоректний місяць: " + month);
        }
    }

    public void setYear(int year) {
        if(year >= 1) {
            this.year = year;
        } else {
            System.out.println("Некоректний рік: " + year);
        }
    }

    public Date() {
        day = 1;
        month = 1;
        year = 2000;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return format();
    }

    private String format() {
        return String.format("%02d.%02d.%04d", day, month, year);
    }
}
