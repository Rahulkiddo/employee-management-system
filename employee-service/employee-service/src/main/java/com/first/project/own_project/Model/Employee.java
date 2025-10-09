package com.first.project.own_project.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Employee")
public class Employee {

    @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;

    private String firstName;
    private String lastName;

    @Column(unique = true, length = 10)
    private String mobileNo;

//    @ManyToOne
//    @JoinColumn(name = "department_id", nullable = false)
//    private Department department;
    
    private int department_id;
    
    @Column(length = 10)
    private String gender;

    private int basicSalary;

    @Column
    private int age;

    private String location;
    private String address;
    private String state;

    @Column(nullable = false)
    private String country = "India";

    private String designation;

    private LocalDate dob;
    private LocalDate doj;

    @Column(unique = true)
    private String emailId;

    private int hike;
    private int bonus;
    private int incentive;
    private int grossSalary;
    
    
	public Employee(int employeeId, String firstName, String lastName, String mobileNo,
			String gender, int basicSalary, int age, String location, String address, String state, String country,
			String designation, LocalDate dob, LocalDate doj, String emailId, int hike, int bonus, int incentive,
			int grossSalary, int department_id) {
		super();
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mobileNo = mobileNo;
		this.gender = gender;
		this.basicSalary = basicSalary;
		this.age = age;
		this.location = location;
		this.address = address;
		this.state = state;
		this.country = country;
		this.designation = designation;
		this.dob = dob;
		this.doj = doj;
		this.emailId = emailId;
		this.hike = hike;
		this.bonus = bonus;
		this.incentive = incentive;
		this.grossSalary = grossSalary;
		this.department_id = department_id;
	}
	
	public Employee() {}
	
	public Employee(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	public Employee(int i, String string, String string2, double d, double e) {}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(int basicSalary) {
		this.basicSalary = basicSalary;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public LocalDate getDoj() {
		return doj;
	}

	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public int getHike() {
		return hike;
	}

	public void setHike(int hike) {
		this.hike = hike;
	}

	public int getBonus() {
		return bonus;
	}

	public void setBonus(int bonus) {
		this.bonus = bonus;
	}

	public int getIncentive() {
		return incentive;
	}

	public void setIncentive(int incentive) {
		this.incentive = incentive;
	}

	public int getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(int grossSalary) {
		this.grossSalary = grossSalary;
	}

	public int getDepartment_id() {
		return department_id;
	}

	public void setDepartment_id(int department_id) {
		this.department_id = department_id;
	}
}
