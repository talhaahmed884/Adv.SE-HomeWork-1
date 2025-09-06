package com.cpp.homeWork1.aggregation;

/**
 * A CourseTwo class to represent the Name, list of Instructors, and list of Textbooks of the course. It aggregates
 * list of Instructors and Textbooks.
 */
public class CourseTwo {
    private String name;
    private Instructor[] instructors;
    private Textbook[] textbooks;

    /**
     * no-argument constructor of the Course class.
     */
    public CourseTwo() {
        this.name = "";
        /*
         * not creating objects for instructor and textbook as according to aggregation principles, the life cycle of
         * aggregated objects shouldn't be dependent on the life cycle of the parent class.
         * */
        this.instructors = null;
        this.textbooks = null;
    }

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param name, instructors, and textbooks of a course.
     */
    public CourseTwo(String name, Instructor[] instructors, Textbook[] textbooks) {
        this.name = name;
        this.instructors = instructors;
        this.textbooks = textbooks;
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
     * getter method to return the instructors of the course.
     *
     * @return instructors of the course.
     */
    public Instructor[] getInstructors() {
        return this.instructors;
    }

    /**
     * setter method to set the instructors of the course.
     *
     * @param instructors of the course.
     */
    public void setInstructors(Instructor[] instructors) {
        this.instructors = instructors;
    }

    /**
     * getter method to return the textbooks of the course.
     *
     * @return textbooks of the course.
     */
    public Textbook[] getTextbooks() {
        return textbooks;
    }

    /**
     * setter method to set the textbooks of the course.
     *
     * @param textbooks of the course.
     */
    public void setTextbooks(Textbook[] textbooks) {
        this.textbooks = textbooks;
    }

    /**
     * displays the course name, instructor's first & last name, title, and author name of the textbooks.
     */
    public void print() {
        System.out.println("Course name: " + this.name);
        for (int i = 0; i < this.instructors.length; i++) {
            System.out.printf("Course Instructor %d name: %s %s\n", i + 1, this.instructors[i].getFirstName(), this.instructors[i].getLastName());
        }
        for (int i = 0; i < this.textbooks.length; i++) {
            System.out.printf("Text book %d title: %s\n", i + 1, this.textbooks[i].getTitle());
            System.out.printf("Text book %d author: %s\n", i + 1, this.textbooks[i].getAuthor());
        }
    }
}
