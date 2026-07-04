package practice.dc.project.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import practice.dc.project.entity.testentity;

import practice.dc.project.service.testservice;

@RestController
@RequestMapping("/api/test")
public class testcontroller {

     private final testservice service;

    public testcontroller(testservice service) {
        this.service = service;
    }




     
      // Get Employee By ID
    @GetMapping("/search/{id}")
    public ResponseEntity<testentity> getEmployeeById(@PathVariable int id) {

        testentity employee = service.getEmployeeById(id);

        if (employee != null) {
            return ResponseEntity.ok(employee);
        }

        return ResponseEntity.notFound().build();
    }

    // Get Test By Name
     @GetMapping("/name/{name}")
    public ResponseEntity<testentity> getEmployeeByName(@PathVariable String name) {

        testentity employee = service.getEmployeeByName(name);

        if (employee != null) {
            return ResponseEntity.ok(employee);
        }

        return ResponseEntity.notFound().build();
    }


      // Create Employee
    @PostMapping
    public ResponseEntity<testentity> createEmployee(@RequestBody testentity employee) {

        testentity savedEmployee = service.createEmployee(employee);

        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    // Update test
     
    @PutMapping("update/{id}")

    public ResponseEntity<testentity> updateEmployee(@PathVariable int id, @RequestBody testentity employeeDetails) {


        testentity updatedEmployee = service.updateEmployee(id, employeeDetails);

    if (updatedEmployee != null) {
        return ResponseEntity.ok(updatedEmployee);
    }

    return ResponseEntity.notFound().build();

    }
 
   
    
}
