package com.randhir.corejava;

import javax.swing.filechooser.FileSystemView;
import java.io.File;

public class FileHandlingProgram {
    public static void main(String[] args) {
        FileSystemView fsv = FileSystemView.getFileSystemView();
        File[]  drives = File.listRoots();

        for(File drive : drives){
            System.out.println("Drive Name : "+drive);
            System.out.println("Type of Drive : "+fsv.getSystemTypeDescription(drive));
            System.out.println("Total Space in GB : "+drive.getTotalSpace()/(1024*1024*1024));
            System.out.println("Free Space in GB : "+drive.getFreeSpace()/(1024*1024*1024));
            System.out.println("Usable Space in GB : "+drive.getUsableSpace()/(1024*1024*1024));
        }
    }
}
