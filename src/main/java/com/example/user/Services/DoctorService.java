package com.example.user.Services;

import java.util.List;

import com.example.user.Entities.Doctor;

public interface DoctorService {
	Doctor addDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);

    List<Doctor> getDoctorsBySpecialization(String specialization);

    Doctor updateDoctor(Long id, Doctor updatedDoctor);

    void deleteDoctor(Long id);
	
	

}
