package com.cpp.homeWork1.aggregation;

public class AggregationDriverOne {
    //    TODO: add list of instructor and textbooks and rework the print method
    public static void main(String[] args) {
        Textbook textbook = new Textbook("Clean Code", "Robert Cecil Martin", "Prentice Hall PTR imprint");
        Instructor instructor = new Instructor("Nima", "Davarpanah", "3-2636");
        Course course = new Course("Advanced Software Engineering", instructor, textbook);

        course.print();
    }
}
