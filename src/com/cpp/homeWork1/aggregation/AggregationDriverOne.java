package com.cpp.homeWork1.aggregation;

public class AggregationDriverOne {
    public static void main(String[] args) {
//        displaying a course information with single instructor and textbook.
        Textbook textbook = new Textbook("Clean Code", "Robert Cecil Martin", "Prentice Hall PTR imprint");
        Instructor instructor = new Instructor("Nima", "Davarpanah", "3-2636");
        Course course = new Course("Advanced Software Engineering", instructor, textbook);
        course.print();
        System.out.println();

//        displaying a course information with multiple instructors and textbooks.
        Textbook[] textbookList = new Textbook[2];
        textbookList[0] = new Textbook("Generative Deep Learning: Teaching Machines To Paint, Write, Compose, and Play 2nd Edition", "David Foster", "O'Reilly Media");
        textbookList[1] = new Textbook("Pattern Recognition and Machine Learning (Information Science and Statistics)", "Christopher M. Bishop", "Springer");

        Instructor[] instructorList = new Instructor[2];
        instructorList[0] = new Instructor("Sai Chandra", "Kosaraju", "Bldg 8 Rm 348");
        instructorList[1] = new Instructor("Mike", "Henry", "Bldg 8 Rm 349");

        CourseTwo courseTwo = new CourseTwo("Generative AI", instructorList, textbookList);
        courseTwo.print();
    }
}
