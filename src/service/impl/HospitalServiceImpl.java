package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Hospital;
import models.Patient;
import service.HospitalService;

import java.util.*;
import java.util.stream.Collectors;

public class HospitalServiceImpl implements HospitalService {
    private Database database;

    public HospitalServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addHospital(Hospital hospital) {
        database.getHospitals().add(hospital);
        return "Hospital saved!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        return database.getHospitals()
                .stream()
                .filter(hospital -> hospital.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Hospital> getAllHospital() {
        return database.getHospitals();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        return database.getHospitals()
                .stream()
                .filter(hospital -> hospital.getId().equals(id))
                .findFirst()
                .map(Hospital::getPatients)
                .orElse(new ArrayList<>());
    }

    @Override
    public String deleteHospitalById(Long id) {
        boolean deleted = database.getHospitals()
                .removeIf(hospital -> hospital.getId().equals(id));
        if (deleted) {
            return "Hospital deleted successfully";
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> hospitals = new HashMap<>();
        return database.getHospitals()
                .stream()
                .filter(hospital -> hospital.getAddress().equalsIgnoreCase(address))
                .collect(Collectors.toMap(
                        Hospital::getHospitalName,
                        hospital -> hospital
                ));
    }
}
