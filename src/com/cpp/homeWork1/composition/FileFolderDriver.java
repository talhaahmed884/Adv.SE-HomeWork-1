package com.cpp.homeWork1.composition;

public class FileFolderDriver {
    public static void main(String[] args) {
        Folder appFolder = new Folder("app");
        appFolder.addSubFolder(new Folder("config"));
        appFolder.addSubFolder(new Folder("controllers"));
        appFolder.addSubFolder(new Folder("library"));
        appFolder.addSubFolder(new Folder("migrations"));
        appFolder.addSubFolder(new Folder("models"));
        appFolder.addSubFolder(new Folder("views"));

        Folder sourceFilesFolder = new Folder("Source Files");
        sourceFilesFolder.addSubFolder(new Folder(".phalcon"));
        sourceFilesFolder.addSubFolder(appFolder);
        sourceFilesFolder.addSubFolder(new Folder("cache"));
        sourceFilesFolder.addSubFolder(new Folder("public"));
        sourceFilesFolder.addFile(".htaccess");
        sourceFilesFolder.addFile(".htrouter.php");
        sourceFilesFolder.addFile("index.html");

        Folder phpDemo1Folder = new Folder("php_demo1");
        phpDemo1Folder.addSubFolder(sourceFilesFolder);
        phpDemo1Folder.addSubFolder(new Folder("Include Path"));
        phpDemo1Folder.addSubFolder(new Folder("Remote Files"));
        phpDemo1Folder.print();

//        deleting nested folder named app and displaying the hierarchy again.
        phpDemo1Folder.deleteSubFolder("app");
        System.out.println();
        phpDemo1Folder.print();

//        deleting nested folder named public and displaying the hierarchy again.
        phpDemo1Folder.deleteSubFolder("public");
        System.out.println();
        phpDemo1Folder.print();
    }
}
