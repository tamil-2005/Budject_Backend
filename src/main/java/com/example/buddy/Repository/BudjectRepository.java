package com.example.buddy.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.buddy.Entity.Budject;

public interface BudjectRepository extends JpaRepository<Budject , Integer> {

	List<Budject> findByEmail(String email);
	

}
