package com.own.project.department_service.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Department")
public class Department {
	
	@Id
	private int department_id;
	
	private String department_name;
	
	private String department_head;
	
	private String contact_email;
	
	private String contact_number;


	

	public Department(int department_id, String department_name,
			String department_head, String contact_email, String contact_number) {
		super();
		this.department_id = department_id;
		this.department_name = department_name;
		this.department_head = department_head;
		this.contact_email = contact_email;
		this.contact_number = contact_number;
	}
	
	public Department() {}

	public int getDepartment_id() {
		return department_id;
	}

	public void setDepartment_id(int department_id) {
		this.department_id = department_id;
	}

	public String getDepartment_name() {
		return department_name;
	}

	public void setDepartment_name(String department_name) {
		this.department_name = department_name;
	}

	public String getDepartment_head() {
		return department_head;
	}

	public void setDepartment_head(String department_head) {
		this.department_head = department_head;
	}

	public String getContact_email() {
		return contact_email;
	}

	public void setContact_email(String contact_email) {
		this.contact_email = contact_email;
	}

	public String getContact_number() {
		return contact_number;
	}

	public void setContact_number(String contact_number) {
		this.contact_number = contact_number;
	}
}
