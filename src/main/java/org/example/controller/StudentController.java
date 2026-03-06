package org.example.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Student;
import org.example.service.StudentService;

import java.util.List;

public class StudentController {
    StudentService studentService = new StudentService();

    public void displaystudents() throws Exception{
        List<Student> student = studentService.displayallstudents();
        ObjectMapper objectMapper=new ObjectMapper();
        String json = objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(student);
        System.out.println(json);

    }

}
