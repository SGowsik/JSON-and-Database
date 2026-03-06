package org.example;

import org.example.controller.StudentController;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws Exception {

        StudentController studentController=new StudentController();
        studentController.displaystudents();
    }
}
