package com.example.user.Repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.Entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

	List<Doctor> findBySpecialization(String specialization);

	

}
