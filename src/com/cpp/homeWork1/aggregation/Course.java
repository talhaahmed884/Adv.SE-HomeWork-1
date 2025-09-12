package com.cpp.homeWork1.aggregation;

/**
 * A Course class to represent the Name, Instructor, and Textbook of the course. It aggregates Instructor and Textbook.
 */
public class Course {
    private String name;
    private Instructor instructor;
    private Textbook textbook;

    /**
     * no-argument constructor of the Course class.
     */
    public Course() {
        this.name = "";
        /*
         * not creating objects for instructor and textbook as according to aggregation principles, the life cycle of
         * aggregated objects shouldn't be dependent on the life cycle of the parent class.
         * */
        this.instructor = null;
        this.textbook = null;
    }

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param name, instructor, and textbook of a course.
     */
    public Course(String name, Instructor instructor, Textbook textbook) {
        this.name = name;
        this.instructor = instructor;
        this.textbook = textbook;
    }

    /**
     * getter method to return the name of the course.
     *
     * @return name of the course.
     */
    public String getName() {
        return this.name;
    }

    /**
     * setter method to set the name of the course.
     *
     * @param name of the course.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * getter method to return the instructor of the course.
     *
     * @return instructor of the course.
     */
    public Instructor getInstructor() {
        return this.instructor;
    }

    /**
     * setter method to set the instructor of the course.
     *
     * @param instructor of the course.
     */
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    /**
     * getter method to return the textbook of the course.
     *
     * @return textbook of the course.
     */
    public Textbook getTextbook() {
        return this.textbook;
    }

    /**
     * setter method to set the textbook of the course.
     *
     * @param textbook of the course.
     */
    public void setTextbook(Textbook textbook) {
        this.textbook = textbook;
    }

    /**
     * displays the course name, instructor first & last name, textbook title, and author name of the textbook.
     */
    public void print() {
        System.out.println("Course name: " + this.name);
        System.out.println("Course Instructor name: " + this.instructor.getFirstName() + " " + this.instructor.getLastName());
        System.out.println("Text book title: " + this.textbook.getTitle());
        System.out.println("Text book author: " + this.textbook.getAuthor());
    }
}
