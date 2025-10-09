package com.own.project.department_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.own.project.department_service.Model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer>{

}
