package ua.edu.kibit;

public class Athlete extends Person {

    private double weightKg;

    public Athlete() {
        super();
        weightKg = 0;
    }

    public Athlete(String name, String surname, double weightKg, Date birthdate) {
        super(name, surname, birthdate);
        this.weightKg = weightKg;
    }

    @Override
    public String getRole() {
        return "sportsman";
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        if(weightKg > 0) {
            this.weightKg = weightKg;
        } else {
            System.out.println(" Некоректна вага: " + weightKg);
        }
    }

    @Override
    public String  toString() {
        return super.toString() + " вага" + String.format("%.1f", weightKg) + "кг";
    }
}