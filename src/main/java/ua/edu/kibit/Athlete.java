package ua.edu.kibit;

public class Athlete {
    private String name;
    private String surname;
    private double weightKg;
    private Date birthdate;

    public Athlete() {
        name = "невідомо";
        surname = "невідомо";
        weightKg = 0;
        birthdate = new Date();
    }

    public Athlete(String name, String surname, double weightKg, Date birthdate) {
        this.name = name;
        this.surname = surname;
        this.weightKg = weightKg;
        this.birthdate = birthdate;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setWeightKg(double weightKg) {
        if(weightKg > 0) {
            this.weightKg = weightKg;
        } else {
            System.out.println(" Некоректна вага: " + weightKg);
        }
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public void printInfo() {
        System.out.println("Ім'я: " + name);
        System.out.println("Прізвище: " + surname);
        System.out.println("Вага: " + weightKg);
        System.out.println("Дата народження:" + birthdate.format());
    }
}
