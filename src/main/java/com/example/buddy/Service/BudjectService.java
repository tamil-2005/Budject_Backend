package com.example.buddy.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.buddy.Entity.Budject;
import com.example.buddy.Repository.BudjectRepository;

@Service
public class BudjectService {
	
	
	
	@Autowired
    private BudjectRepository repository;

    public List<Budject> getBudgetsByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Budject createBudget(Budject budget) {
        return repository.save(budget);
    }

    public void deleteBudgetsByEmail(String email) {
        List<Budject> budgets = repository.findByEmail(email);
        repository.deleteAll(budgets);
    }
    
    public void deleteById(int id) {
        repository.findById(id).ifPresent(repository::delete);
    }
}
