package se.iths.pierre.person1.model;

import java.time.LocalDate;

public class Person {


    // public Person(Integer id, String firstName, String lastName, LocalDate dob, double income) {
    //}

    //person attribut
    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;


    //konstruktorn gör till person-objekt.
    public Person(Integer id, String firstName, String lastName, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;


    }

    @Override                          // to string metod
    public String toString() {
        return "person{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", income=" + income +
                '}';
    }

}
