package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Department;
import models.Doctor;
import models.Hospital;
import service.DoctorService;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    private Database database;

    public DoctorServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public Doctor findDoctorById(Long id) {
        return database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDoctors().stream())
                .filter(doctor -> doctor.getId().equals(id))
                .findFirst()
                .orElse(null);
}


    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        Department department = database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDepartments().stream())
                .filter(d -> d.getId().equals(departmentId))
                .findFirst()
                .orElse(null);
        if (department == null) {
            return "Department not found";
        }
        List<Doctor> doctors = database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDoctors().stream())
                .filter(doctor -> doctorsId.contains(doctor.getId()))
                .toList();

        department.getDoctors().addAll(doctors);

        return "Doctors assigned successfully";
    }


    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {

        return database.getHospitals()
                .stream()
                .filter(hospital -> hospital.getId().equals(id))
                .findFirst()
                .map(Hospital::getDoctors)
                .orElse(new ArrayList<>());
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        return database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getDepartments().stream())
                .filter(department -> department.getId().equals(id))
                .findFirst()
                .map(Department::getDoctors)
                .orElse(new ArrayList<>());
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        Hospital hospital = database.getHospitals()
                .stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst()
                .orElse(null);
        if (hospital != null) {
            hospital.getDoctors().add(doctor);
            return "Doctor added successfully";
        }
        throw new NotFoundException("Not found with id " + hospitalId);
    }

    @Override
    public void removeById(Long id) {
      Doctor removeD = null;
        for (Hospital hospital : database.getHospitals()) {
            for (Doctor doctor : hospital.getDoctors()) {
                if(doctor.getId() == id){
                    removeD = doctor;
                }
            }
            database.getHospitals().remove(removeD);

        }
    }

    @Override
    public String updateById(Long id, Doctor doctor) {
        for (Hospital hospital : database.getHospitals()) {
            for (Doctor d : hospital.getDoctors()) {
                if (d.getId() == id) {
                    d.setFirstName(doctor.getFirstName());
                    d.setLastName(doctor.getLastName());
                    d.setGender(doctor.getGender());
                    d.setExperienceYear(doctor.getExperienceYear());
                }
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }
}
