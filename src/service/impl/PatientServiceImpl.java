package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Hospital;
import models.Patient;
import service.PatientService;

import java.util.*;
import java.util.stream.Collectors;

public class PatientServiceImpl implements PatientService {
    private Database  database;

    public PatientServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        Hospital hospital = database.getHospitals()
                .stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (hospital != null) {
            hospital.getPatients().addAll(patients);
            return "Patients added successfully";
        }

        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public Patient getPatientById(Long id) {
        return database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getPatients().stream())
                .filter(patient -> patient.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> patientMap = new HashMap<>();
        return database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getPatients().stream())
                .collect(Collectors.toMap(
                        Patient::getAge,
                        patient -> patient,
                        (p1, p2) -> p1
                ));
            }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> patients = new ArrayList<>();
        if (ascOrDesc.equalsIgnoreCase("asc")) {
            return database.getHospitals()
                    .stream()
                    .flatMap(hospital -> hospital.getPatients().stream())
                    .sorted(Comparator.comparingInt(Patient::getAge))
                    .toList();
        } else {
            return database.getHospitals()
                    .stream()
                    .flatMap(hospital -> hospital.getPatients().stream())
                    .sorted(Comparator.comparingInt(Patient::getAge).reversed())
                    .toList();
        }
    }
    @Override
    public String add(Long hospitalId, Patient patient) {

        Hospital hospital = database.getHospitals()
                .stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst()
                .orElse(null);
        if (hospital != null) {
            hospital.getPatients().add(patient);
            return "Patient added successfully";
        }
        throw new NotFoundException("Not found with id " + hospitalId);
    }

    @Override
    public void removeById(Long id) {
        database.getHospitals().forEach(hospital -> hospital.getPatients()
                .removeIf(patient -> patient.getId().equals(id)));
        }

    @Override
    public String updateById(Long id, Patient patient) {
        Patient foundPatient = database.getHospitals()
                .stream()
                .flatMap(hospital -> hospital.getPatients().stream())
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (foundPatient != null) {

            foundPatient.setFirstName(patient.getFirstName());
            foundPatient.setLastName(patient.getLastName());
            foundPatient.setAge(patient.getAge());
            foundPatient.setGender(patient.getGender());

            return "Patient updated successfully";
                }
        throw new NotFoundException("Not found with id " + id);
    }
}
