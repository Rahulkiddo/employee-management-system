package com.first.project.own_project.DTO;

import java.time.LocalDate;

import org.hibernate.validator.constraints.UniqueElements;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.first.project.own_project.Model.Employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDTO {

    @Positive
    private int employeeId;

    @NotBlank
    @Size(max = 50)
    private String firstName;

    @Size(max = 50)
    private String lastName;

    @Pattern(regexp = "^\\d{10}$", message = "Mobile number must be 10 digits")
    private String mobileNo;

    @NotBlank
    private String genderIdentity;

    @Min(value = 1000, message = "Basic salary must be at least 1000")
    private int basicSalary;

    @Min(20)
    @Max(60)
    private int age;

    @NotBlank
    private String location;

    @Size(max = 255)
    private String address;

    @NotBlank
    private String state;

    @NotBlank
    private String country;

    @NotBlank
    private String designation;

    @Past
    private LocalDate dob;

    private LocalDate doj;

    private String emailId;

    private int hike;

    private int bonus;

    private int incentive;

    @Min(0)
    private int grossSalary;

    @Positive
    private int departmentID;

    private String departmentName;

    private String departmentHead;

    private String deptContactEmail;

 //   @Pattern(regexp = "^\\d{10}$", message = "Department contact number must be 10 digits")
    private String deptContactNum;



	public EmployeeDTO(int employeeId, String firstName, String lastName, String mobileNo, String genderIdentity,
			int basicSalary, int age, String location, String address, String state, String country, String designation,
			LocalDate dob, LocalDate doj, String emailId, int hike, int bonus, int incentive, int grossSalary,
			int departmentID, String departmentName, String departmentHead,
			String deptContactEmail, String deptContactNum) {
		super();
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mobileNo = mobileNo;
		this.genderIdentity = genderIdentity;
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
		
		this.departmentID = departmentID;
		this.departmentName = departmentName;
		this.departmentHead = departmentHead;
		this.deptContactEmail = deptContactEmail;
		this.deptContactNum = deptContactNum;
	}

	public EmployeeDTO() {}

	public EmployeeDTO(Employee emp) {	}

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

	public String getGenderIdentity() {
		return genderIdentity;
	}

	public void setGenderIdentity(String genderIdentity) {
		this.genderIdentity = genderIdentity;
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

	public int getDepartmentID() {
		return departmentID;
	}

	public void setDepartmentID(int departmentID) {
		this.departmentID = departmentID;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentHead() {
		return departmentHead;
	}

	public void setDepartmentHead(String departmentHead) {
		this.departmentHead = departmentHead;
	}

	public String getDeptContactEmail() {
		return deptContactEmail;
	}

	public void setDeptContactEmail(String deptContactEmail) {
		this.deptContactEmail = deptContactEmail;
	}

	public String getDeptContactNum() {
		return deptContactNum;
	}

	public void setDeptContactNum(String deptContactNum) {
		this.deptContactNum = deptContactNum;
	}
}

