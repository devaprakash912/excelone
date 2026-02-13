package com.example.excelone;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/upload")
    public String uploadExcel(@RequestParam("file") MultipartFile file) {
        service.save(file);
        return "File uploaded and data saved to MySQL";
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAll();
    }
}
