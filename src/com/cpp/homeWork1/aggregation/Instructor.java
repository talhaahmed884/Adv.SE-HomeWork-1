package com.cpp.homeWork1.aggregation;

/**
 * An Instructor class to represent the First name, Last name, and Office number of the Instructor.
 */
public class Instructor {
    private String firstName;
    private String lastName;
    private String officeNumber;

    /**
     * no-argument constructor of the Instructor class.
     */
    public Instructor() {
        this.firstName = "";
        this.lastName = "";
        this.officeNumber = "";
    }

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param firstName, lastName, and officeNumber of an instructor.
     */
    public Instructor(String firstName, String lastName, String officeNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.officeNumber = officeNumber;
    }

    /**
     * getter method to return the first name of an instructor.
     *
     * @return firstName of an instructor.
     */
    public String getFirstName() {
        return this.firstName;
    }

    /**
     * setter method to set the first name of an instructor.
     *
     * @param firstName of an instructor.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * getter method to return the last name of an instructor.
     *
     * @return lastName of an instructor.
     */
    public String getLastName() {
        return this.lastName;
    }

    /**
     * setter method to set the last name of an instructor.
     *
     * @param lastName of an instructor.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * getter method to return the office number of an instructor.
     *
     * @return officeNumber of an instructor.
     */
    public String getOfficeNumber() {
        return this.officeNumber;
    }

    /**
     * setter method to set the office number of an instructor.
     *
     * @param officeNumber of an instructor.
     */
    public void setOfficeNumber(String officeNumber) {
        this.officeNumber = officeNumber;
    }
}
