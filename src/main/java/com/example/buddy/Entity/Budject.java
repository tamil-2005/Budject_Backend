package com.example.buddy.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Budject")
public class Budject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    
    @Column(name = "user_email")
    private String email;

    @Column(name = "Budject_amount")
    private Long amount;


    @Column(name = "Budject_type")
    private String type;
    
    @Column(name = "Budject_Date")
    private LocalDate date;
    
    @Column(name = "Budject_Description")
    private String description;
	
    @Column(name = "Budject_Category")
    private String category;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Budject(int id, String email, Long amount, String type, LocalDate date, String description,
			String category) {
		super();
		this.id = id;
		this.email = email;
		this.amount = amount;
		this.type = type;
		this.date = date;
		this.description = description;
		this.category = category;
	}

	public Budject() {}

	@Override
	public String toString() {
		return "Budject [id=" + id + ", email=" + email + ", amount=" + amount + ", type=" + type + ", date=" + date
				+ ", description=" + description + ", category=" + category + "]";
	}
	
	
    
}
