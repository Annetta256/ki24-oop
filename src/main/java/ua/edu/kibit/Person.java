package ua.edu.kibit;

public abstract class Person  implements Dated {

    private String name;
    private String surname;
    private Date birthdate;

    public Person() {
        name = "невідомо";
        surname = "невідомо";
        birthdate = new Date();
    }

    public Person(String name, String surname, Date birthdate) {
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setBirthdate(Date birthdate) {
        if (birthdate != null) {
            this.birthdate = birthdate;
        } else {
            System.out.println("Birthdate cannot be null");
        }
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public abstract String getRole();

    @Override
    public Date getDate() {
        return birthdate;
    }

    @Override
    public String toString() {
        return getRole() + ": " + name + " " + surname + " " + birthdate;
    }
}