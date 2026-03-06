package org.example.service;

import org.example.model.Student;
import org.example.repository.ProductRepository;

import java.util.List;

public class StudentService {
    ProductRepository productRepository = new ProductRepository();

    public List<Student>displayallstudents()throws Exception{
        return productRepository.findallstudents();
    }
}
