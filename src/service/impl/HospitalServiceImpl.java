package service.impl;

import db.Database;
import exception.NotFoundException;
import models.Hospital;
import models.Patient;
import service.HospitalService;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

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
        for (Hospital h : database.getHospitals()) {
            if(h.getId() == id){
                return h;
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public List<Hospital> getAllHospital() {
        return database.getHospitals();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        for (Hospital h : database.getHospitals()) {
            if(h.getId() == id){
                return h.getPatients();
            }
        }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public String deleteHospitalById(Long id) {
        Iterator <Hospital> iterator = database.getHospitals().iterator();
            while (iterator.hasNext()){
                if(iterator.next().getId() == id){
                    iterator.remove();
                    return "Deleted";
                }
            }
        throw new NotFoundException("Not found with id " + id);
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> hospitals = new HashMap<>();
        for (Hospital hospital : database.getHospitals()) {
            if(hospital.getAddress().equalsIgnoreCase(address)){
                hospitals.put(hospital.getHospitalName(), hospital);
                return hospitals;
            }
        }
        throw new NotFoundException("Not found with address " + address);
    }
}
