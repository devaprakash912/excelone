package com.example.excelone;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public void save(MultipartFile file) {
        List<Employee> employees = ExcelHelper.excelToEmployees(file);
        repository.saveAll(employees);
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }
}
