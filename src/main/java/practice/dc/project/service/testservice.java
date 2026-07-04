package practice.dc.project.service;

import org.springframework.stereotype.Service;


import practice.dc.project.entity.testentity;
import practice.dc.project.repository.testrepository;

/**
 * testservice
 */
@Service
public class testservice {

    final testrepository repository;

    public testservice(testrepository repository) {
        this.repository = repository;
    }


    public testentity getEmployeeById(int id) {
        return repository.findById(id).orElse(null);
    }

    public testentity getEmployeeByName(String name) {
        return repository.findByName(name).orElse(null);
    }

    public testentity createEmployee(testentity employee) {
        return repository.save(employee);
    }


   public testentity updateEmployee(Integer id, testentity employee) {

    testentity existingEmployee = repository.findById(id).orElse(null);

    if (existingEmployee != null) {
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());

        return repository.save(existingEmployee);
    }

    return null;
}

    
}