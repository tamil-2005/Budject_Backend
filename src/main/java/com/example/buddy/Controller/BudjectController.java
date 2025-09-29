package com.example.buddy.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.buddy.Entity.Budject;
import com.example.buddy.Service.BudjectService;


//@CrossOrigin(origins = "*")


@RestController
@RequestMapping("/budject")
public class BudjectController {

    @Autowired
    private BudjectService service;


    @GetMapping("/email/{email}")
    public List<Budject> getBudgetsByEmail(@PathVariable String email) {
        return service.getBudgetsByEmail(email);
    }

    @PostMapping
    public Budject createBudget(@RequestBody Budject budget) {
        return service.createBudget(budget);
    }

    @DeleteMapping("/email/{email}")
    public ResponseEntity<Void> deleteBudgetsByEmail(@PathVariable String email) {
    	service.deleteBudgetsByEmail(email);
        return ResponseEntity.noContent().build();
    }
    
    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deleteBudgetById(@PathVariable int id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    
}