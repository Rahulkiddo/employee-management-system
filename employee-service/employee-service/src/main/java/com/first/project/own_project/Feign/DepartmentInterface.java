package com.first.project.own_project.Feign;

import java.util.List;
import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.first.project.own_project.DTO.DepartmentDTO;

@Configuration
@FeignClient(name = "department-service")
public interface DepartmentInterface {
	
	@GetMapping("/department/api/v1")
	public List<DepartmentDTO> getAllDepartment();
	
	@GetMapping("/department/api/v1/{id}")
	public DepartmentDTO getDepartmentById(@PathVariable int id);

}
