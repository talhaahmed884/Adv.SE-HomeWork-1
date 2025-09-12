package com.cpp.homeWork1.composition;

import java.util.ArrayList;

/**
 * A Folder class to represent the Folder name, list of files in the folder, and list of sub-folders in the folder.
 */
public class Folder {
    private final ArrayList<File> files;
    private final ArrayList<Folder> subFolders;
    private String folderName;

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param folderName of the current folder. The list of files and sub-folders are initialized.
     */
    public Folder(String folderName) {
        this.files = new ArrayList<>();
        this.subFolders = new ArrayList<>();
        this.folderName = folderName;
    }

    /**
     * getter method to return the list of files contained in the folder.
     *
     * @return files in the folder.
     */
    public ArrayList<File> getFiles() {
        return this.files;
    }

    /**
     * setter method to add the file in the folder.
     *
     * @param fileName to be added to the folder.
     */
    public void addFile(String fileName) {
        for (File file : this.files) {
            if (file.getFileName().equals(fileName)) {
                return;
            }
        }
        this.files.add(new File(fileName));
    }

    /**
     * getter method to return the list of sub-folders contained in the folder.
     *
     * @return subFolders in the folder.
     */
    public ArrayList<Folder> getSubFolders() {
        return this.subFolders;
    }

    /**
     * setter method to add the sub-folders in the folder.
     *
     * @param subFolder to be added to the folder.
     */
    public void addSubFolder(Folder subFolder) {
        for (Folder folder : this.subFolders) {
            if (folder.folderName.equals(subFolder.folderName)) {
                return;
            }
        }
        this.subFolders.add(subFolder);
    }

    /**
     * delete method to delete the sub-folder in the current or nested folders.
     *
     * @param subFolderName in the current or nested folders.
     */
    public void deleteSubFolder(String subFolderName) {
        this.deleteSubFolderRecursive(subFolderName);
    }

    /**
     * delete method to recursively delete the sub-folder in the current or nested folders.
     *
     * @param subFolderName in the current or nested folders.
     */
    private boolean deleteSubFolderRecursive(String subFolderName) {
        for (int a = 0; a < this.subFolders.size(); a++) {
            if (this.subFolders.get(a).folderName.equals(subFolderName)) {
                this.subFolders.remove(a);
                return true;
            } else {
                if (this.subFolders.get(a).deleteSubFolderRecursive(subFolderName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * delete method to delete the file in a folder.
     *
     * @param folderName and fileName for deletion.
     */
    public void deleteFile(String folderName, String fileName) {
        this.deleteFileRecursive(folderName, fileName);
    }

    /**
     * delete method to recursively delete the file in a folder.
     *
     * @param folderName and fileName for deletion.
     */
    private boolean deleteFileRecursive(String folderName, String fileName) {
        if (this.folderName.equals(folderName)) {
            for (int a = 0; a < this.files.size(); a++) {
                if (this.files.get(a).getFileName().equals(fileName)) {
                    this.files.remove(a);
                    return true;
                }
            }
        } else {
            for (Folder folder : this.subFolders) {
                if (folder.deleteFileRecursive(folderName, fileName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * getter method to return the current folder name.
     *
     * @return folderName of the current folder.
     */
    public String getFolderName() {
        return this.folderName;
    }

    /**
     * setter method to set the folder name of the current folder.
     *
     * @param folderName of the current folder.
     */
    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    /**
     * displays the current folder name, it's files, nested folders, and all their files.
     */
    public void print() {
        this.print(0);
    }

    /**
     * displays recursively the current folder name, it's files, nested folders, and all their files.
     */
    private void print(int depth) {
        this.printDepth(depth);
        System.out.println("Folder name: " + this.folderName);
        for (Folder subFolder : this.subFolders) {
            subFolder.print(depth + 1);
        }
        for (File file : this.files) {
            this.printDepth(depth + 1);
            file.print();
        }
    }

    /**
     * helper method to print the hierarchy of the files and folders correctly.
     */
    private void printDepth(int depth) {
        for (int a = 0; a < depth; a++) {
            System.out.print("\t");
        }
    }
}
