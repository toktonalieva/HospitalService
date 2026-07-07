package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Department;
import models.Hospital;
import service.DepartmentService;

import java.util.Iterator;
import java.util.List;

public class DepartmentImpl implements DepartmentService {
    private Database database;

    public DepartmentImpl(Database database) {
        this.database = database;
    }

    @Override
    public List<models.Department> getAllDepartmentByHospital(Long id) {

        for (Hospital hospital : database.getHospitals()) {
            if (hospital.getId().equals(id)) {
                return hospital.getDepartments();
            }
        }
        throw  new NotFoundException("Not found");
    }
    

    @Override
    public models.Department findDepartmentByName(String name) {
        for (Hospital hospital : database.getHospitals()) {
            for (Department department : hospital.getDepartments()) {
                if (department.getDepartmentName().equalsIgnoreCase(name)) {
                    return department;
                }
            }
        }
        throw  new NotFoundException("Not found  name " + name);
    }

    @Override
    public String add(Long hospitalId, models.Department department) {
        for (Hospital hospital : database.getHospitals()) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getDepartments().add(department);
                return "Department added successfully";
            }
        }
        return "Hospital not found";
    }


    @Override
    public void removeById(Long id) {
        for (Hospital hospital : database.getHospitals()) {
            hospital.getDepartments().removeIf(department -> department.getId().equals(id));
        }
    }


    @Override
    public String updateById(Long id, models.Department department){
        for (Hospital hospital : database.getHospitals()) {
            for (Department departments : hospital.getDepartments()) {
                if (departments.getId().equals(id)) {
                    departments.setDepartmentName(department.getDepartmentName());
                    return "Department updated successfully";
                }
            }
        }
        return "Department not found";
        }
    }

