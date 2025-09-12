package com.cpp.homeWork1.composition;

/**
 * A File class to represent the Name of the file.
 */
public class File {
    private String fileName;

    /**
     * no-argument constructor of the File class.
     */
    public File() {
        this.fileName = "";
    }

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param fileName of a file.
     */
    public File(String fileName) {
        this.fileName = fileName;
    }

    /**
     * getter method to return the name of the file.
     *
     * @return fileName of the file.
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * setter method to set the name of the file.
     *
     * @param fileName of the file.
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * displays the file name.
     */
    public void print() {
        System.out.println("File name: " + fileName);
    }
}
