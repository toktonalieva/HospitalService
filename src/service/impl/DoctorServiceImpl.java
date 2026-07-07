package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Department;
import models.Doctor;
import models.Hospital;
import service.DoctorService;

import java.util.Iterator;
import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    private Database database;

    public DoctorServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public Doctor findDoctorById(Long id) {
        for (Hospital hospital : database.getHospitals()) {
            for (Doctor doctor : hospital.getDoctors()) {
                if (doctor.getId().equals(id)) {
                    return doctor;
                }

            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        Department foundDepartment = null;
        for (Hospital hospital : database.getHospitals()) {
            for (Department department : hospital.getDepartments()) {
                if (department.getId().equals(departmentId)) {
                    foundDepartment = department;
                    break;
                }
            }
        }
        if (foundDepartment == null) {
            return "Department not found";
        }
        for (Long doctorId : doctorsId) {
            Doctor doctor = findDoctorById(doctorId);
            if (doctor != null) {
                foundDepartment.getDoctors().add(doctor);
            }

        }
        return "Doctors assigned successfully";
    }


    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital hospital : database.getHospitals()) {
            if (hospital.getId().equals(id)) {
                return hospital.getDoctors();
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Hospital hospital : database.getHospitals()) {
            for (Department department : hospital.getDepartments()) {
                if (department.getId().equals(id)) {
                    return department.getDoctors();
                }
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital hospital : database.getHospitals()) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getDoctors().add(doctor);
                return "Doctor added successfully";
            }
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
