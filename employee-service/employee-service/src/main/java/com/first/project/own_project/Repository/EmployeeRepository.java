package com.first.project.own_project.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	public List<Employee> findAll();
	
	public Optional<Employee> findById(int id);
	
	public Employee save(Employee employee);
	
	public Employee deleteById(int id);
	
//	public String saveAll(List<Employee> employee);

}
