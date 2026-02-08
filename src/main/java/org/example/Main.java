package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");



//        getEntry(0, 0): expected output= . Description:  Initial cell (0,0) is empty; should return empty string.
//
//                addEntry(2, 3, 'hello', 'tahoma', 24, true, false): expected output= null. Description:  Add bold text 'hello' at (2,3).
//
//                getEntry(2, 3): expected output= hello-tahoma-24-b. Description:  Confirm serialization format for bold without italic.
//
//                addRow(2): expected output= null. Description:  Insert new row at index 2, shifting original row 2 (with 'hello') to row 3.
//
//        getEntry(3, 3): expected output= hello-tahoma-24-b. Description:  'hello' shifted down to row 3 after row insertion.
//
//                getEntry(2, 3): expected output= . Description:  The new empty row at index 2 has no content.

        Spreadsheet ss=new Spreadsheet();
        System.out.println(ss.getEntry(0, 0));
        ss.addEntry(2,3,"hello","tahoma",24,true,false);
        System.out.println(ss.getEntry(2, 3));

        ss.addRow(2);
        System.out.println(ss.getEntry(3, 3));

        System.out.println(ss.getEntry(2, 3)+" Hi");

      //  System.out.println(ss.getEntry(2, 3));


    }
}