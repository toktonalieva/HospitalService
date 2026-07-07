package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Hospital;
import models.Patient;
import service.PatientService;

import java.util.*;

public class PatientServiceImpl implements PatientService {
    private Database  database;

    public PatientServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital h : database.getHospitals()) {
            if(h.getId() == id){
                h.getPatients().addAll(patients);
                return "Patients added!";
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public Patient getPatientById(Long id) {
        for (Hospital h : database.getHospitals()) {
            for (Patient patient : h.getPatients()) {
                if (patient.getId() == id) {
                    return  patient;
            }
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> patientMap = new HashMap<>();
        for (Hospital hospital : database.getHospitals()) {
            for (Patient patient : hospital.getPatients()) {
                patientMap.put(patient.getAge(), patient);
            }
        }
        return patientMap;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> patients = new ArrayList<>();
        for (Hospital hospital : database.getHospitals()) {
            patients.addAll(hospital.getPatients());
        }
        if (ascOrDesc.equalsIgnoreCase("asc")) {
            patients.sort(Comparator.comparingInt(Patient::getAge));
        } else if (ascOrDesc.equalsIgnoreCase("desc")) {
            patients.sort(Comparator.comparingInt(Patient::getAge).reversed()
            );
        }return patients;
    }
    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital hospital : database.getHospitals()) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getPatients().add(patient);
                return "Patient added successfully";
            }
        }
        throw new NotFoundException("Not found with id " + hospitalId);
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital : database.getHospitals()) {
            hospital.getPatients()
                    .removeIf(patient -> patient.getId().equals(id));
        }
    }

    @Override
    public String updateById(Long id, Patient patient) {
        for (Hospital hospital : database.getHospitals()) {
            for (Patient p : hospital.getPatients()) {
                if (p.getId().equals(id)) {
                    p.setFirstName(patient.getFirstName());
                    p.setLastName(patient.getLastName());
                    p.setAge(patient.getAge());
                    p.setGender(patient.getGender());
                    return "Patient updated successfully";
                }
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }
}
