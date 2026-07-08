package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Department;
import models.Hospital;
import service.DepartmentService;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DepartmentImpl implements DepartmentService {
    private Database database;

    public DepartmentImpl(Database database) {
        this.database = database;
    }

    @Override
    public List<models.Department> getAllDepartmentByHospital(Long id) {
        return database.getHospitals().stream()
                .filter(hospital -> hospital.getId() == id).findFirst()
                .map(Hospital::getDepartments).orElse(new ArrayList<>());

    }
    

    @Override
    public models.Department findDepartmentByName(String name) {
        return database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDepartments().stream())
                .filter(department ->
                        department.getDepartmentName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String add(Long hospitalId, models.Department department) {
        Hospital hospital = database.getHospitals()
                .stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst()
                .orElse(null);
        if (hospital != null) {
            hospital.getDepartments().add(department);
            return "Department added successfully";
        }
        return "Hospital not found";
    }

    @Override
    public void removeById(Long id) {
        database.getHospitals().forEach(hospital -> hospital.getDepartments()
                .removeIf(department -> department.getId().equals(id)));
    }


    @Override
    public String updateById(Long id, models.Department department){
        Department foundDepartment = database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDepartments().stream())
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (foundDepartment != null) {
            foundDepartment.setDepartmentName(department.getDepartmentName());
            return "Department updated successfully";
        }
        return "Department not found";
        }
    }

